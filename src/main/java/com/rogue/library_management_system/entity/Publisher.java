package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

/**
 * Publisher entity - represents book publishers
 */
@Entity
@Table(name = "publishers")
@Data
@NoArgsConstructor
public class Publisher{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Publisher name is required")
    private String name;

    // One-to-Many relationship: One publisher can publish many books
    @OneToMany(mappedBy = "publisher")
    private Set<Book> books = new HashSet<>();

    public Publisher(String name) {
        this.name = name;
    }
}