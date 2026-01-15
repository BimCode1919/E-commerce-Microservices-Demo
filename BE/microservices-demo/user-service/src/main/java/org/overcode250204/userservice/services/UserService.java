package org.overcode250204.userservice.services;

import org.overcode250204.userservice.dtos.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserDTO req);
    UserDTO getUser(String id);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(UserDTO req, String username);
    void deleteUser(String username);
}
