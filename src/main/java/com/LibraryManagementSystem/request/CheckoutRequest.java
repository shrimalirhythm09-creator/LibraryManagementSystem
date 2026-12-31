package com.LibraryManagementSystem.request;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CheckoutRequest {

    private Long bookId;
    private Integer checkoutDates = 14;
    private String notes;
}
