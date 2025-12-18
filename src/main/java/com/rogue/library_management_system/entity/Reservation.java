package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Reservation entity - manages waitlists for popular books
 * Follows FIFO (First-In-First-Out) principle
 */
@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One relationship: Many reservations for one book
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    // Many-to-One relationship: Many reservations for one member
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime expiresAt; // When reservation automatically cancels

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;

    // Reservation status lifecycle
    public enum Status {
        ACTIVE,      // Waiting for book
        FULFILLED,   // Book was issued to this reservation
        CANCELLED,   // Member cancelled or system expired
        EXPIRED      // Automatically cancelled after expiry
    }

    public Reservation(Book book, Member member, int expiryDays) {
        this.book = book;
        this.member = member;
        this.createdAt = LocalDateTime.now();
        this.expiresAt = LocalDateTime.now().plusDays(expiryDays);
        this.status = Status.ACTIVE;
    }

    // Business logic methods
    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }

    public void fulfill() {
        this.status = Status.FULFILLED;
    }

    public void cancel() {
        this.status = Status.CANCELLED;
    }
}