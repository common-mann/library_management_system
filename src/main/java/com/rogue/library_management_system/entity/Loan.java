package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Loan entity - tracks each borrowing event
 * This is the core of the library borrowing system
 */
@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
public class Loan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One relationship: Many loans for one book copy
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "copy_id", nullable = false)
    private BookCopy copy;

    // Many-to-One relationship: Many loans for one member
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false)
    private LocalDateTime issuedAt;

    @Column(nullable = false)
    private LocalDateTime dueAt;

    private LocalDateTime returnedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;

    @CreationTimestamp
    private LocalDateTime createdAt;

    // Loan status lifecycle
    public enum Status {
        ACTIVE,     // Currently borrowed
        OVERDUE,    // Not returned by due date
        RETURNED,   // Successfully returned
        LOST        // Book reported lost
    }

    public Loan(BookCopy copy, Member member, LocalDateTime dueAt) {
        this.copy = copy;
        this.member = member;
        this.issuedAt = LocalDateTime.now();
        this.dueAt = dueAt;
        this.status = Status.ACTIVE;
    }

    // Business logic methods
    public boolean isOverdue() {
        return LocalDateTime.now().isAfter(dueAt) && status == Status.ACTIVE;
    }

    public long getOverdueDays() {
        if (!isOverdue()) return 0;
        return java.time.Duration.between(dueAt, LocalDateTime.now()).toDays();
    }

    public void returnBook() {
        this.returnedAt = LocalDateTime.now();
        this.status = Status.RETURNED;
        this.copy.setStatus(BookCopy.Status.AVAILABLE);
    }

    public void markOverdue() {
        if (isOverdue()) {
            this.status = Status.OVERDUE;
        }
    }
}