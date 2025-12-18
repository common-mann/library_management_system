package com.rogue.library_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * AuditLog entity - immutable record of all significant actions in the system
 * Crucial for security, debugging, and compliance
 */
@Entity
@Table(name = "audit_logs")
@Data
@NoArgsConstructor
public class AuditLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One relationship: Many logs from one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user; // Could be null for system actions

    @Column(nullable = false)
    private String action; // e.g., "BOOK_ISSUED", "USER_REGISTERED"

    private String entityType; // e.g., "Book", "Loan", "User"
    private Long entityId;     // ID of the affected entity

    @CreationTimestamp
    private LocalDateTime timestamp;

    // JSON field for flexible additional data
    @JdbcTypeCode(SqlTypes.JSON)
    // @Column(columnDefinition = "jsonb")
    private Map<String, Object> metadata;

    public AuditLog(User user, String action, String entityType, Long entityId, Map<String, Object> metadata) {
        this.user = user;
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.metadata = metadata;
        this.timestamp = LocalDateTime.now();
    }

    // Static factory methods for common actions
    public static AuditLog loginSuccess(User user) {
        return new AuditLog(user, "LOGIN_SUCCESS", "User", user.getId(), Map.of("ip", "unknown"));
    }

    public static AuditLog bookIssued(User user, Long loanId, String bookTitle) {
        return new AuditLog(user, "BOOK_ISSUED", "Loan", loanId, 
                Map.of("bookTitle", bookTitle, "issuedAt", LocalDateTime.now().toString()));
    }
}