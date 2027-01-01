package com.LibraryManagementSystem.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CheckoutRequest {

    private Long bookId;
    @NotNull(message = "Checkout days are required")
    @Min(value = 1, message = "Checkout days must be at least 1")
    @Max(value = 30, message = "Checkout days cannot exceed 30")
    private Integer checkoutDates;
    private String notes;
}
