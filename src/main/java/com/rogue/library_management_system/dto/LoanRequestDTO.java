package com.rogue.library_management_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTO for loan creation requests
 * Includes validation annotations
 */
@Data
public class LoanRequestDTO {
    @NotNull(message = "Member ID is required")
    private Long memberId;
    
    @NotNull(message = "Book copy barcode is required")
    private String copyBarcode;
}