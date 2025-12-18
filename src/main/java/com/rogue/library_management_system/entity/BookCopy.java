package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * BookCopy entity - represents physical copies of a book
 * This is what actually gets borrowed by members
 */
@Entity
@Table(name = "book_copies")
@Data
@NoArgsConstructor
public class BookCopy {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String barcode; // Unique identifier for physical copy

    // Many-to-One relationship: Many copies belong to one book
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.AVAILABLE;

    private String locationCode; // Where the book is physically located

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Status enum with clear state transitions
    public enum Status {
        AVAILABLE,      // Can be borrowed
        ON_LOAN,        // Currently borrowed
        RESERVED,       // Reserved for a specific member
        MAINTENANCE,    // Being repaired/processed
        LOST           // Cannot be borrowed
    }

    public BookCopy(String barcode, Book book, String locationCode) {
        this.barcode = barcode;
        this.book = book;
        this.locationCode = locationCode;
        this.status = Status.AVAILABLE;
    }

    // Business logic methods
    public boolean isAvailable() {
        return status == Status.AVAILABLE;
    }

    public boolean canBeBorrowed() {
        return status == Status.AVAILABLE || status == Status.RESERVED;
    }
}