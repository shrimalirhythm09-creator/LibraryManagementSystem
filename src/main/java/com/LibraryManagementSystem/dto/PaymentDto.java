package com.LibraryManagementSystem.dto;

import com.LibraryManagementSystem.domain.PaymentGateaway;
import com.LibraryManagementSystem.domain.PaymentStatus;
import com.LibraryManagementSystem.domain.PaymentType;
import com.LibraryManagementSystem.model.Subscription;
import com.LibraryManagementSystem.model.User;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDto {

    private Long id;

    private Long userId;
    private String userName;
    private String userEmail;
    private Long bookLoanId;
    private Long subscriptionId;
    private User user;

    private Subscription subscription;

    private PaymentType paymentType;

    private PaymentStatus paymentStatus;

    private PaymentGateaway gateaway;

    private Long amount;
    private String  transactionId;
    private String gateawayPaymentId;
    private String gateawayOrderId;

    private String gateawaySignature;
   private String paymentMeathod;
    private String description;

    private String failureReason;
   private Integer retryCount;

    private LocalDateTime initatedAt;

    private LocalDateTime completedAt;

    private LocalDateTime updatedAt;

    private LocalDateTime created;
}
