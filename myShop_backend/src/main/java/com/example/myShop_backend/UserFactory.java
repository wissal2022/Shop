package com.example.myShop_backend;


import com.example.myShop_backend.model.Role;
import com.example.myShop_backend.model.User;

public class UserFactory {

    public static User createUser(String fullName, String email, String passwordHash, Role role) {
        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPasswordHash(passwordHash);
        user.setRole(role);
        return user;
    }
}