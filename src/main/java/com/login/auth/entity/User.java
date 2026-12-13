package com.login.auth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "USERS")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "public_id")
    private UUID publicId;

    @Column(length = 255, nullable = false)
    private String name;

    @Column(name = "email", length = 255, nullable = false)
    private String email;

    @Column(length = 255, nullable = false)
    private String password;

    protected User() {}

    public User(String name, String email, String password) {
        this.publicId = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.password = password;
    }
}
