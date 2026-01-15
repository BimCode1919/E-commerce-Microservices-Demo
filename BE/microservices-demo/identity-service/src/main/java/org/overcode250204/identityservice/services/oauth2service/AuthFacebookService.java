package org.overcode250204.identityservice.services.oauth2service;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.dtos.FacebookDTO;
import org.overcode250204.identityservice.dtos.TokenDTO;
import org.overcode250204.identityservice.dtos.UserProfileDTO;
import org.overcode250204.identityservice.entities.RoleEntity;
import org.overcode250204.identityservice.entities.AccountEntity;
import org.overcode250204.identityservice.enums.AuthProvider;
import org.overcode250204.identityservice.exceptions.ResourceNotFoundException;
import org.overcode250204.identityservice.httpclient.ProfileClient;
import org.overcode250204.identityservice.repository.RoleRepository;
import org.overcode250204.identityservice.repository.AccountRepository;
import org.overcode250204.identityservice.services.jwtservice.JwtService;
import org.overcode250204.identityservice.utils.AuthUtils;
import org.overcode250204.identityservice.utils.CookieUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AuthFacebookService {

    @Value("${facebook.client.id}")
    private String clientId;

    @Value("${facebook.client.secret}")
    private String clientSecret;

    @Value("${facebook.redirect.uri}")
    private String redirectUri;

    @Value("${facebook.token.uri}")
    private String tokenUri;

    @Value("${facebook.user-info.uri}")
    private String userInfoUri;

    @Value("${facebook.auth.uri}")
    private String authUri;

    private final AccountRepository accountRepository;
    private final JwtService jwtService;
    private final RoleRepository roleRepository;
    private final ProfileClient profileClient;

    public TokenDTO loginWithFacebook(String code, HttpServletResponse response) {
        FacebookDTO fbUser = getUserInfo(code);

        String facebookId = fbUser.getId();
        String name = fbUser.getName();
        String email = fbUser.getEmail();
        AccountEntity user = accountRepository.findByEmail(email)
                .orElseGet(() -> {
                    AccountEntity newUser = new AccountEntity();
                    newUser.setEmail(email != null ? email : facebookId);
                    newUser.setAuthProvider(AuthProvider.FACEBOOK);
                    newUser.setPasswordHash("FACEBOOK_USER");
                    RoleEntity role = roleRepository.findByRoleName("ROLE_USER")
                            .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
                    newUser.setRole(Collections.singleton(role));

                    AccountEntity savedUser = accountRepository.save(newUser);
                    try {
                        UserProfileDTO profileDTO = new UserProfileDTO();
                        profileDTO.setAccountId(savedUser.getAccountId());
                        profileDTO.setEmail(email != null ? email : "");
                        profileDTO.setFirstName(name.split(" ")[0]);
                        profileDTO.setLastName(name.split(" ").length > 1 ? name.split(" ")[1] : "");
                        profileDTO.setPhoneNumber("");
                        profileDTO.setAddress("");

                        profileClient.createUserProfile(profileDTO);
                    } catch (Exception e) {
                        accountRepository.delete(savedUser);
                        throw new RuntimeException("Failed to create profile in user-service: " + e.getMessage());
                    }
                    return savedUser;
                });



        String accessToken = jwtService.generateAccessToken(
                user.getAccountId().toString(), AuthUtils.getRoles(user), AuthUtils.getPermissions(user)
        );
        String refreshToken = jwtService.generateRefreshToken(
                user.getAccountId().toString()
        );

        CookieUtils.addRefreshTokenCookie(response, refreshToken);
        TokenDTO tokenDTO = new TokenDTO();
        tokenDTO.setAccessToken(accessToken);
        tokenDTO.setRefreshToken(refreshToken);
        return tokenDTO;
    }

    public void facebookLoginUrl(HttpServletResponse response) throws IOException {
        String facebookLoginUrl = authUri
                + "?client_id=" + clientId
                + "&redirect_uri=" + redirectUri
                + "&state=" + URLEncoder.encode("randomStringOrJson", StandardCharsets.UTF_8)
                + "&scope=email,public_profile";

        response.sendRedirect(facebookLoginUrl);
    }

    public FacebookDTO getUserInfo(String code) {
        RestTemplate restTemplate = new RestTemplate();

        String tokenRequestUrl = tokenUri
                + "?client_id=" + clientId
                + "&redirect_uri=" + redirectUri
                + "&client_secret=" + clientSecret
                + "&code=" + code;
        TokenDTO tokenResponse = restTemplate.getForObject(tokenRequestUrl, TokenDTO.class);
        if (tokenResponse == null || tokenResponse.getAccessToken() == null) {
            throw new RuntimeException("Failed to get Facebook access token");
        }

        String accessToken = tokenResponse.getAccessToken();

        String userInfoRequestUrl = userInfoUri + "&access_token=" + accessToken;
        FacebookDTO userInfo = restTemplate.getForObject(userInfoRequestUrl, FacebookDTO.class);

        if (userInfo == null || userInfo.getId() == null) {
            throw new RuntimeException("Failed to get Facebook user info");
        }

        return userInfo;
    }
}

