package com.example.auth_api.auth.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Table(name = "users")
@Entity
@Data
public class User {
    @Id
    @Column(name = "id")
    @GeneratedValue
    private UUID id;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    public User() { }

    public User(UUID id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }
}
