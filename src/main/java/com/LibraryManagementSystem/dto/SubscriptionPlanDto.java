
package com.LibraryManagementSystem.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionPlanDto {

    private Long id;

    @NotBlank(message = "Plan code is required")
    @Size(max = 50, message = "Plan code cannot exceed 50 characters")
    private String planCode;

    @NotBlank(message = "Plan name is required")
    @Size(max = 100, message = "Plan name cannot exceed 100 characters")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer durationDays;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", message = "Price cannot be negative")
    @Digits(integer = 10, fraction = 2,
            message = "Price must have at most 10 integer digits and 2 decimal places")
    private BigDecimal price;

    @NotBlank(message = "Currency is required")
    @Pattern(regexp = "^[A-Z]{3}$",
            message = "Currency must be a valid 3-letter uppercase currency code")
    private String currency;

    @NotNull(message = "Maximum books allowed is required")
    @Positive(message = "Maximum books allowed must be greater than zero")
    private Integer maxBookAllowed;

    @NotNull(message = "Maximum days per book is required")
    @Positive(message = "Maximum days per book must be greater than zero")
    private Integer maxDaysPerBook;

    @Size(max = 50, message = "Badge text cannot exceed 50 characters")
    private String badgeText;

    private Boolean isActive = true;

    private Boolean isFeatured = false;

    @PositiveOrZero(message = "Display order cannot be negative")
    private Integer displayOrder = 0;

    @Size(max = 1000, message = "Admin notes cannot exceed 1000 characters")
    private String adminNotes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;

    private String updatedBy;
}
