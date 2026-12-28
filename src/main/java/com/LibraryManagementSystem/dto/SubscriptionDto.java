package com.LibraryManagementSystem.dto;


import com.LibraryManagementSystem.model.SubscriptionPlan;
import com.LibraryManagementSystem.model.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionDto {


    private Long planId;
    private String  planName;
    private String  planCode;
    private String   price;
    private String  currency;
    private Integer maxBooksAllowed;
    private Integer maxDaysPerBooks;
    private Boolean autoRenew;
    private LocalDateTime cancelledAt;
    private String cancelReason;
    private String notes;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive = true;
    private Boolean isExpired;
    private Boolean isValid;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
