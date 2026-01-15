package org.overcode250204.userservice.services.impl;

import lombok.RequiredArgsConstructor;
import org.overcode250204.userservice.dtos.UserDTO;
import org.overcode250204.userservice.entities.UserEntity;
import org.overcode250204.userservice.exception.BadRequestException;
import org.overcode250204.userservice.exception.ResourceNotFoundException;
import org.overcode250204.userservice.repositories.UserRepository;
import org.overcode250204.userservice.services.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDTO createUser(UserDTO req) {
        if (req.getAccountId() == null) {
            throw new BadRequestException("AccountId is required");
        }
        if (userRepository.findByAccountId(req.getAccountId()).isPresent()) {
            throw new BadRequestException("User with account id " + req.getAccountId() + " is duplicated");
        }
        UserEntity user = convertToEntity(req);
        user.setCreatedAt(LocalDateTime.now());
        return convertToUserDTO(userRepository.save(user));
    }

    @Override
    public UserDTO getUser(String id) {
        UUID userId = UUID.fromString(id);
        return convertToUserDTO(userRepository.findByAccountId(userId).orElseThrow(() -> new ResourceNotFoundException("User not found!")));
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::convertToUserDTO).toList();
    }

    @Override
    public UserDTO updateUser(UserDTO req, String username) {
        UserEntity user = userRepository.findByAccountId(UUID.fromString(username)).orElseThrow(() -> new ResourceNotFoundException("User not found!"));
        user.setEmail(req.getEmail());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setAddress(req.getAddress());
        return convertToUserDTO(userRepository.save(user));
    }

    @Override
    public void deleteUser(String username) {
        userRepository.deleteByAccountId(UUID.fromString(username));
    }

    private UserDTO convertToUserDTO (UserEntity entity) {
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setAccountId(entity.getAccountId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setAddress(entity.getAddress());
        dto.setEmail(entity.getEmail());
        dto.setPhoneNumber(entity.getPhoneNumber());
        dto.setCreateAt(entity.getCreatedAt());
        return dto;
    }

    private UserEntity convertToEntity(UserDTO dto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAccountId(dto.getAccountId());
        userEntity.setAddress(dto.getAddress());
        userEntity.setPhoneNumber(dto.getPhoneNumber());
        userEntity.setFirstName(dto.getFirstName());
        userEntity.setLastName(dto.getLastName());
        userEntity.setCreatedAt(dto.getCreateAt());
        userEntity.setEmail(dto.getEmail());
        return userEntity;
    }

}
