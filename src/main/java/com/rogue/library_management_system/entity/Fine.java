package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Fine entity - tracks financial penalties for overdue books
 * Acts as a ledger for all fine-related transactions
 */
@Entity
@Table(name = "fines")
@Data
@NoArgsConstructor
public class Fine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One-to-One relationship: One fine per loan (when applicable)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    @Column(nullable = false, precision = 10, scale = 2) // Decimal with 2 places
    private BigDecimal amount;

    @CreationTimestamp
    private LocalDateTime calculatedAt;

    private LocalDateTime settledAt; // When fine was paid

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    // Fine status lifecycle
    public enum Status {
        PENDING,  // Fine calculated but not paid
        PAID,     // Fine has been paid
        WAIVED    // Fine was waived by staff
    }

    public Fine(Loan loan, BigDecimal amount) {
        this.loan = loan;
        this.amount = amount;
        this.calculatedAt = LocalDateTime.now();
        this.status = Status.PENDING;
    }

    // Business logic methods
    public void payFine() {
        this.settledAt = LocalDateTime.now();
        this.status = Status.PAID;
    }

    public void waiveFine() {
        this.status = Status.WAIVED;
    }

    public boolean isSettled() {
        return status == Status.PAID || status == Status.WAIVED;
    }
}
