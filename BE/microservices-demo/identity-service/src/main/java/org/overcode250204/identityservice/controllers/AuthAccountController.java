package org.overcode250204.identityservice.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.base.BaseResponse;
import org.overcode250204.identityservice.dtos.AccountDTO;
import org.overcode250204.identityservice.dtos.TokenDTO;
import org.overcode250204.identityservice.services.authaccountservice.AuthAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication")
@RequiredArgsConstructor
public class AuthAccountController {

    private final AuthAccountService authAccountService;

    @PostMapping("/register")
    public BaseResponse<String> register(@Valid @RequestBody AccountDTO accountDTO) {
        String data = authAccountService.register(accountDTO);
        return new BaseResponse<>(HttpStatus.OK.value(), "Registration Successful", data);
    }

    @PostMapping("/login")
    public BaseResponse<TokenDTO> login(@Valid @RequestBody AccountDTO accountDTO, HttpServletResponse response) {
        TokenDTO data = authAccountService.login(accountDTO, response);
        return new BaseResponse<>(HttpStatus.OK.value(), "Login success", data);
    }

    @PostMapping("/logout")
    public BaseResponse<?> logout(HttpServletResponse response) {
        authAccountService.logout(response);
        return new BaseResponse<>(HttpStatus.OK.value(), "Logout successful", null);
    }

    @PostMapping("/refresh-token")
    public BaseResponse<TokenDTO> refreshToken(HttpServletRequest request) {
        TokenDTO data = authAccountService.refreshToken(request);
        return new BaseResponse<>(HttpStatus.OK.value(), "Refresh token success", data);
    }

}

