package com.coworking.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name ="full_name",nullable = false,length = 100)
    @NotBlank
    private String fullName;

    @Column(name = "email", nullable = false, unique = true, length = 254)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "role", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.USER;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected User(){}

    public UUID getId(){return id;}
    public String getFullName(){return fullName;}
    public String getEmail(){return email;}
    public UserRole getRole(){ return role;}
    public OffsetDateTime getCreatedAt(){return createdAt;}
    public OffsetDateTime getUpdatedAt(){return updatedAt;}

    public  void setFullName(String newFullName){
        fullName = newFullName;
    }
    public void setEmail(String newEmail){
        email = newEmail;
    }



}

