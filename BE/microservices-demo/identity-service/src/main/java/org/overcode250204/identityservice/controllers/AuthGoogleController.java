package org.overcode250204.identityservice.controllers;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.base.BaseResponse;
import org.overcode250204.identityservice.dtos.TokenDTO;
import org.overcode250204.identityservice.services.oauth2service.AuthGoogleService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/google")
@RequiredArgsConstructor
public class AuthGoogleController {

    private final AuthGoogleService authGoogleService;

    @GetMapping("/callback")
    public BaseResponse<TokenDTO> googleCallback(
            @RequestParam("code") String code,
            HttpServletResponse response
    ) {
        TokenDTO loginResponse = authGoogleService.loginWithGoogle(code, response);
        return new BaseResponse<>(HttpStatus.OK.value(), "Login with Google successful", loginResponse);
    }
}
