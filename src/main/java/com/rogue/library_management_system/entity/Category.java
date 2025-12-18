package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

/**
 * Category entity - for organizing books by genre/topic
 */
@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
public class Category {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Category name is required")
    private String name;

    @Column(unique = true)
    private String slug; // URL-friendly version of name

    // Many-to-Many relationship: A category can contain many books
    @ManyToMany(mappedBy = "categories")
    private Set<Book> books = new HashSet<>();

    public Category(String name, String slug) {
        this.name = name;
        this.slug = slug;
    }
}