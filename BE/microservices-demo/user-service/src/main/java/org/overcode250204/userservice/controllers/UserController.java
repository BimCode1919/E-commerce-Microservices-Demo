package org.overcode250204.userservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.overcode250204.userservice.base.BaseResponse;
import org.overcode250204.userservice.dtos.UserDTO;
import org.overcode250204.userservice.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/")
    public BaseResponse<List<UserDTO>> getAllUsers(@RequestHeader("X-User-Name") String username) {
        List<UserDTO> users = userService.getAllUsers();
        return new BaseResponse<>(HttpStatus.OK.value(), "Get all users successful.", users);
    }

    @PostMapping("/")
    public BaseResponse<UserDTO> createUser(@RequestBody UserDTO userDTO ) {
        UserDTO user = userService.createUser(userDTO);
        return new BaseResponse<>(HttpStatus.OK.value(), "Create user successful.", user);

    }

    @PutMapping("/")
    public BaseResponse<UserDTO> updateUser(@RequestHeader("X-User-Name") String username, @RequestBody @Valid UserDTO dto) {
        UserDTO user = userService.updateUser(dto, username);
        return new BaseResponse<>(HttpStatus.OK.value(), "Update user successful.", user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/")
    public BaseResponse<UserDTO> deleteUser(@RequestHeader("X-User-Name") String username, @RequestBody @Valid UserDTO req) {
        userService.deleteUser(username);
        return new BaseResponse<>(HttpStatus.OK.value(), "Delete user successful.", null);
    }

    @GetMapping("/user")
    public BaseResponse<UserDTO> getUserById(@RequestHeader("X-User-Name") String username) {
        UserDTO user = userService.getUser(username);
        return new BaseResponse<>(HttpStatus.OK.value(), "Get user successful.", user);
    }


}
