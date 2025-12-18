package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * User entity for authentication and authorization.
 * This stores login credentials and role-based access control.
 * 
 * Why separate from Member? 
 * - User handles authentication (login)
 * - Member handles library-specific data (loans, reservations)
 * - This separation follows Single Responsibility Principle
 */
@Entity
@Table(name = "users") // 'user' is a reserved keyword in PostgreSQL
@Data // Lombok annotation - generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok - generates no-args constructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "Password hash is required")
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.GUEST; // Default role

    @Column(nullable = false)
    private Boolean enabled = true;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Enum for user roles - follows least privilege principle
    public enum Role {
        GUEST,        // Can only search/browse
        MEMBER,       // Can borrow books
        LIBRARIAN,    // Can manage loans, reservations
        ADMIN         // Full system access
    }

    // Custom constructor without auto-generated fields
    public User(String email, String passwordHash, Role role) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.enabled = true;
    }
}