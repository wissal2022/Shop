package com.example.myShop_backend.DTO;

import javax.management.relation.Role;

import lombok.Data;

@Data
public class UserResponseDTO {
    private Long userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
    private Role role;
}
