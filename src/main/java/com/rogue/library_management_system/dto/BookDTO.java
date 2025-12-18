package com.rogue.library_management_system.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * BookDTO - Data Transfer Object for Book entities
 * 
 * Why use DTOs?
 * - Control what data is exposed via API
 * - Prevent entity serialization issues
 * - Customize data structure for frontend needs
 * - Separate persistence layer from API layer
 */
@Data
@NoArgsConstructor
public class BookDTO {
    private Long id;
    private String isbn;
    private String title;
    private String subtitle;
    private String description;
    private String language;
    private Integer publicationYear;
    private String publisherName;
    private List<String> authors;
    private List<String> categories;
    private Long totalCopies;
    private Long availableCopies;
    
    // Static factory method to convert Entity to DTO
    public static BookDTO fromEntity(com.rogue.library_management_system.entity.Book book, 
                                   Long totalCopies, Long availableCopies) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setIsbn(book.getIsbn());
        dto.setTitle(book.getTitle());
        dto.setSubtitle(book.getSubtitle());
        dto.setDescription(book.getDescription());
        dto.setLanguage(book.getLanguage());
        dto.setPublicationYear(book.getPublicationYear());
        dto.setPublisherName(book.getPublisher() != null ? book.getPublisher().getName() : null);
        dto.setAuthors(book.getAuthors().stream().map(author -> author.getName()).toList());
        dto.setCategories(book.getCategories().stream().map(category -> category.getName()).toList());
        dto.setTotalCopies(totalCopies);
        dto.setAvailableCopies(availableCopies);
        return dto;
    }
}