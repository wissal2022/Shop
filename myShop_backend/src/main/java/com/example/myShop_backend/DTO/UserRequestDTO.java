package com.example.myShop_backend.DTO;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
}