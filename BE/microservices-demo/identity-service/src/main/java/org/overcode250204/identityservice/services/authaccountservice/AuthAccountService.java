package org.overcode250204.identityservice.services.authaccountservice;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.overcode250204.identityservice.dtos.AccountDTO;
import org.overcode250204.identityservice.dtos.TokenDTO;
import org.overcode250204.identityservice.dtos.UserProfileDTO;
import org.overcode250204.identityservice.entities.RoleEntity;
import org.overcode250204.identityservice.entities.AccountEntity;
import org.overcode250204.identityservice.enums.AuthProvider;
import org.overcode250204.identityservice.exceptions.BadRequestException;
import org.overcode250204.identityservice.exceptions.ResourceNotFoundException;
import org.overcode250204.identityservice.exceptions.UnauthorizedException;
import org.overcode250204.identityservice.httpclient.ProfileClient;
import org.overcode250204.identityservice.repository.RoleRepository;
import org.overcode250204.identityservice.repository.AccountRepository;
import org.overcode250204.identityservice.services.jwtservice.CustomUserDetailsService;
import org.overcode250204.identityservice.services.jwtservice.JwtService;
import org.overcode250204.identityservice.utils.AuthUtils;
import org.overcode250204.identityservice.utils.CookieUtils;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@EnableFeignClients
@Slf4j
public class AuthAccountService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserDetailsService customUserDetailsService;
    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final ProfileClient profileClient;

    public String register(AccountDTO accountDTO) {
        if(accountRepository.existsByPhoneNumber(accountDTO.getPhoneNumber())) {
            throw new BadRequestException("Phone number already in use");
        }

        AccountEntity user = new AccountEntity();
        user.setPhoneNumber(accountDTO.getPhoneNumber());
        user.setAuthProvider(AuthProvider.LOCAL);
        user.setPasswordHash(passwordEncoder.encode(accountDTO.getPassword()));
        Optional<RoleEntity> role = roleRepository.findByRoleName("ROLE_USER");
        user.setRole(role.map(Collections::singleton).orElseThrow(()
                -> new ResourceNotFoundException("Default role not found")));

        accountRepository.save(user);
        try {
            UserProfileDTO profileDTO = new UserProfileDTO();
            profileDTO.setAccountId(user.getAccountId());
            profileDTO.setFirstName(accountDTO.getFirstName());
            profileDTO.setLastName(accountDTO.getLastName());
            profileDTO.setEmail(accountDTO.getEmail());
            profileDTO.setPhoneNumber(accountDTO.getPhoneNumber());
            profileDTO.setAddress(accountDTO.getAddress());
            profileClient.createUserProfile(profileDTO);
        }  catch (feign.FeignException fe) {
            log.error("Profile creation failed. Feign status: {}, body: {}", fe.status(), fe.contentUTF8(), fe);
            accountRepository.delete(user);
            throw new RuntimeException(
                    "Failed to create profile. User-service returned status " + fe.status() +
                            " with body: " + fe.contentUTF8()
            );

        } catch (Exception e) {
            log.error("Unexpected error during profile creation", e);
            accountRepository.delete(user);
            throw new RuntimeException("Failed to create profile due to unexpected error: " + e.getMessage());
        }

        return "Registration successful";
    }

    public TokenDTO login(AccountDTO accountDTO, HttpServletResponse response) {
        AccountEntity user = accountRepository.findByPhoneNumber(accountDTO.getPhoneNumber())
                .orElseThrow(() -> new BadRequestException("Invalid phone number or password"));
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            accountDTO.getPhoneNumber(),
                            accountDTO.getPassword()
                    )
            );
        } catch (Exception e) {
            throw new BadRequestException("Invalid phone number or password");
        }




        String accessToken = jwtService.generateAccessToken(user.getAccountId().toString(), AuthUtils.getRoles(user), AuthUtils.getPermissions(user));
        String refreshToken = jwtService.generateRefreshToken(user.getAccountId().toString());
        CookieUtils.addRefreshTokenCookie(response, refreshToken);
        TokenDTO tokenDTO = new TokenDTO();
        tokenDTO.setAccessToken(accessToken);
        return tokenDTO;

    }

    public void logout(HttpServletResponse response) {
        CookieUtils.clearRefreshTokenCookie(response);
    }

    public TokenDTO refreshToken(HttpServletRequest request) {

        String token = CookieUtils.readRefreshTokenFromCookie(request);

        if (token == null) {
            throw new UnauthorizedException("Token is missing");
        }

        try {
            String type = jwtService.getTypeFromToken(token);
            if (!"refresh".equals(type)) {
                throw new UnauthorizedException("Invalid token type");
            }

            String username = jwtService.getUsernameFromToken(token);
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

            if (!jwtService.isTokenValid(token, userDetails)) {
                throw new UnauthorizedException("Token is invalid or expired");
            }

            AccountEntity user = accountRepository.findByAccountId(UUID.fromString(username))
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));




            String newAccessToken = jwtService.generateAccessToken(userDetails.getUsername(), AuthUtils.getRoles(user), AuthUtils.getPermissions(user));
            TokenDTO tokenDTO = new TokenDTO();
            tokenDTO.setAccessToken(newAccessToken);
            return tokenDTO;

        } catch (Exception e) {
            throw new UnauthorizedException("Invalid refresh token");
        }

    }



}

