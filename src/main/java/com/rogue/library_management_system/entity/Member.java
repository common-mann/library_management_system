package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Member entity - extends User with library-specific information
 * Tracks borrowing limits, current loans, and reservations
 */
@Entity
@Table(name = "members")
@Data
@NoArgsConstructor
public class Member {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One-to-One relationship: One user account per member
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipType membershipType;

    @Column(nullable = false)
    private Integer maxLoans; // Maximum number of concurrent loans

    @Column(nullable = false)
    private Integer loanPeriodDays; // How long they can keep books

    // One-to-Many relationship: One member can have many loans
    @OneToMany(mappedBy = "member")
    private Set<Loan> loans = new HashSet<>();

    // One-to-Many relationship: One member can have many reservations
    @OneToMany(mappedBy = "member")
    private Set<Reservation> reservations = new HashSet<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Membership types with different privileges
    public enum MembershipType {
        STUDENT(5, 21),    // 5 books for 21 days
        STAFF(10, 30),     // 10 books for 30 days  
        EXTERNAL(3, 14);   // 3 books for 14 days

        private final int maxLoans;
        private final int loanPeriodDays;

        MembershipType(int maxLoans, int loanPeriodDays) {
            this.maxLoans = maxLoans;
            this.loanPeriodDays = loanPeriodDays;
        }

        public int getMaxLoans() { return maxLoans; }
        public int getLoanPeriodDays() { return loanPeriodDays; }
    }

    public Member(User user, MembershipType membershipType) {
        this.user = user;
        this.membershipType = membershipType;
        this.maxLoans = membershipType.getMaxLoans();
        this.loanPeriodDays = membershipType.getLoanPeriodDays();
    }

    // Business logic methods
    public int getCurrentLoansCount() {
        return (int) loans.stream()
                .filter(loan -> loan.getStatus() == Loan.Status.ACTIVE || loan.getStatus() == Loan.Status.OVERDUE)
                .count();
    }

    public boolean canBorrowMoreBooks() {
        return getCurrentLoansCount() < maxLoans;
    }

    public boolean hasOverdueBooks() {
        return loans.stream().anyMatch(loan -> loan.getStatus() == Loan.Status.OVERDUE);
    }
}