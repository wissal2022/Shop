package com.example.myShop_backend.mapper;

import com.example.myShop_backend.DTO.UserDTO;
import com.example.myShop_backend.model.User;

public class UserMapper {

    // Singleton pattern: instance unique
    private static final UserMapper INSTANCE = new UserMapper();
    private UserMapper() {}
    public static UserMapper getInstance() {
        return INSTANCE;
    }

    public UserDTO toDTO(User user) {
        return UserDTO.builder()
                .userId(user.getUserId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .address(user.getAddress())
                .role(user.getRole().name())
                .build();
    }

    public User toEntity(UserDTO dto) {
        User user = new User();
        user.setUserId(dto.getUserId());
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setAddress(dto.getAddress());
        user.setRole(Enum.valueOf(com.example.myShop_backend.model.Role.class, dto.getRole()));
        return user;
    }
}