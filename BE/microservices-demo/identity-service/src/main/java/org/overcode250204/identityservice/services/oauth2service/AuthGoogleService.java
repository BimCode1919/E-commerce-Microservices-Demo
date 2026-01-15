package org.overcode250204.identityservice.services.oauth2service;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.dtos.TokenDTO;
import org.overcode250204.identityservice.dtos.UserProfileDTO;
import org.overcode250204.identityservice.entities.RoleEntity;
import org.overcode250204.identityservice.entities.AccountEntity;
import org.overcode250204.identityservice.enums.AuthProvider;
import org.overcode250204.identityservice.httpclient.ProfileClient;
import org.overcode250204.identityservice.repository.RoleRepository;
import org.overcode250204.identityservice.repository.AccountRepository;
import org.overcode250204.identityservice.services.jwtservice.JwtService;
import org.overcode250204.identityservice.utils.AuthUtils;
import org.overcode250204.identityservice.utils.CookieUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthGoogleService {

    private final AccountRepository accountRepository;

    private final RoleRepository roleRepository;

    private final JwtService jwtService;

    private final PasswordEncoder passwordEncoder;

    private final RestTemplate restTemplate = new RestTemplate();

    private final ProfileClient profileClient;

    @Value("${google.client.id}")
    private String clientId;

    @Value("${google.client.secret}")
    private String clientSecret;

    @Value("${google.redirect.uri}")
    private String redirectUri;

    @Value("${google.user-info.uri}")
    private String userInfoUri;

    @Value("${google.token.uri}")
    private String tokenUri;

    public TokenDTO loginWithGoogle(String code, HttpServletResponse response) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("code", code);
        params.add("client_id", clientId);
        params.add("client_secret", clientSecret);
        params.add("redirect_uri", redirectUri);
        params.add("grant_type", "authorization_code");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);

        Map<String, Object> googleTokenResponse = restTemplate.postForObject(
                tokenUri,
                request,
                Map.class
        );

        if (googleTokenResponse == null || !googleTokenResponse.containsKey("access_token")) {
            throw new RuntimeException("Failed to get access token from Google");
        }

        String accessToken = (String) googleTokenResponse.get("access_token");

        HttpHeaders userInfoHeaders = new HttpHeaders();
        userInfoHeaders.setBearerAuth(accessToken);
        HttpEntity<String> userInfoRequest = new HttpEntity<>(userInfoHeaders);

        Map<String, Object> userInfo = restTemplate.exchange(
                userInfoUri,
                HttpMethod.GET,
                userInfoRequest,
                Map.class
        ).getBody();

        if (userInfo == null || !userInfo.containsKey("email")) {
            throw new RuntimeException("Cannot get user info from Google");
        }

        String email = (String) userInfo.get("email");
        String name = (String) userInfo.get("name");
        AccountEntity user = accountRepository.findByEmail(email).orElseGet(() -> {
            AccountEntity newUser = new AccountEntity();
            newUser.setEmail(email);
            newUser.setAuthProvider(AuthProvider.GOOGLE);
            newUser.setPasswordHash(passwordEncoder.encode(UUID.randomUUID().toString()));

            RoleEntity userRole = roleRepository.findByRoleName("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            newUser.setRole(Collections.singleton(userRole));

            AccountEntity savedUser = accountRepository.save(newUser);
            try {
                UserProfileDTO profileDTO = new UserProfileDTO();
                profileDTO.setAccountId(savedUser.getAccountId());
                profileDTO.setEmail(email != null ? email : "");
                profileDTO.setFirstName("");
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



        String token = jwtService.generateAccessToken(
                user.getAccountId().toString(), AuthUtils.getRoles(user), AuthUtils.getPermissions(user)
        );

        String refreshToken = jwtService.generateRefreshToken(
                user.getAccountId().toString()
        );

        CookieUtils.addRefreshTokenCookie(response, refreshToken);
        TokenDTO tokenDTO = new TokenDTO();
        tokenDTO.setAccessToken(token);
        return tokenDTO;
    }

}
