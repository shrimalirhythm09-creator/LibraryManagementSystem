package com.LibraryManagementSystem.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.ISBN;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "ISBN is mandatory")
    @ISBN(type = ISBN.Type.ANY, message = "ISBN must be a valid ISBN-10 or ISBN-13")
    private String isbn;

    @NotBlank(message = "Title is mandatory")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @NotBlank(message = "Author name is mandatory")
    @Size(max = 255, message = "Author name must not exceed 255 characters")
    private String author;

    @NotNull(message = "Genre is mandatory")
    @Positive(message = "Genre id must be positive")
    private Long genreId;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String genreName;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String genreCode;

    // Optional, but 1-255 characters if provided
    @Size(min = 1, max = 255, message = "Publisher must be between 1 and 255 characters")
    private String publisher;

    @PastOrPresent(message = "Published date cannot be in the future")
    private LocalDate publishedDate;

    @Size(max = 25, message = "Language must not exceed 25 characters")
    private String language;

    @Positive(message = "Pages must be greater than 0")
    private Integer pages;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @NotNull(message = "Available copies is mandatory")
    @PositiveOrZero(message = "Available copies cannot be negative")
    private Integer availabeCopies;

    @NotNull(message = "Total copies is mandatory")
    @PositiveOrZero(message = "Total copies cannot be negative")
    private Integer totalCopies;

    @DecimalMin(value = "0.00", message = "Price cannot be negative")
    @Digits(integer = 8, fraction = 2, message = "Price allows up to 8 digits and 2 decimals")
    private BigDecimal price;

    @URL(message = "Cover image URL must be a valid URL")
    @Size(max = 500, message = "Cover image URL must not exceed 500 characters")
    private String coverImageUrl;

    private Boolean active;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime createdAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime updatedAt;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean alreadyHaveLoan;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean alreadyHaveReservation;



}