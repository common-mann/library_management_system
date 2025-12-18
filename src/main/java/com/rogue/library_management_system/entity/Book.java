package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Book entity represents the metadata about a book (title, author, etc.)
 * Multiple physical copies (BookCopy) can exist for one Book
 */
@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String isbn; // International Standard Book Number

    @Column(nullable = false)
    @NotBlank(message = "Title is required")
    private String title;

    private String subtitle;
    
    @Column(columnDefinition = "TEXT") // For longer text content
    private String description;
    
    private String language;
    private Integer publicationYear;

    // Many-to-One relationship: Many books can have one publisher
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;

    // Many-to-Many relationship: A book can have multiple authors
    @ManyToMany
    @JoinTable(
        name = "book_authors",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> authors = new HashSet<>();

    // Many-to-Many relationship: A book can belong to multiple categories
    @ManyToMany
    @JoinTable(
        name = "book_categories",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    // One-to-Many relationship: One book can have multiple physical copies
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private Set<BookCopy> copies = new HashSet<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Helper method to add an author
    public void addAuthor(Author author) {
        this.authors.add(author);
        author.getBooks().add(this);
    }

    // Helper method to add a category
    public void addCategory(Category category) {
        this.categories.add(category);
        category.getBooks().add(this);
    }

    // Helper method to create a new copy of this book
    public BookCopy createCopy(String barcode, String locationCode) {
        BookCopy copy = new BookCopy();
        copy.setBarcode(barcode);
        copy.setLocationCode(locationCode);
        copy.setBook(this);
        copy.setStatus(BookCopy.Status.AVAILABLE);
        this.copies.add(copy);
        return copy;
    }
}