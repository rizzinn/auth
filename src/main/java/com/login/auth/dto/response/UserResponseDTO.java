package com.login.auth.dto.response;

import com.login.auth.entity.User;

import java.util.UUID;

public class UserResponseDTO {

    private final UUID publicId;
    private final String name;
    private final String email;
    private final String password;

    public UserResponseDTO (User user) {
        this.publicId = user.getPublicId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.password = user.getPassword();
    }

    public UUID getPublicId() {
        return publicId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
