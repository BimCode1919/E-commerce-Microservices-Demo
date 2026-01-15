package org.overcode250204.identityservice.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.base.BaseResponse;
import org.overcode250204.identityservice.dtos.TokenDTO;
import org.overcode250204.identityservice.services.oauth2service.AuthFacebookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication")
@RequiredArgsConstructor
public class AuthFacebookController {

    private final AuthFacebookService authFacebookService;

    @GetMapping("/authorize/facebook")
    public void redirectToFacebook(HttpServletResponse response) throws IOException {
        authFacebookService.facebookLoginUrl(response);
    }

    @GetMapping("/callback/facebook")
    public BaseResponse<TokenDTO> facebookLogin(
            @RequestParam("code") String code,
            HttpServletResponse response) {
        TokenDTO data = authFacebookService.loginWithFacebook(code, response);
        return new BaseResponse<>(HttpStatus.OK.value(), "Facebook login success", data);
    }
}
