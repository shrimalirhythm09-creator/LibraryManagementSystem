package com.LibraryManagementSystem.model;


import com.LibraryManagementSystem.domain.PaymentGateaway;
import com.LibraryManagementSystem.domain.PaymentStatus;
import com.LibraryManagementSystem.domain.PaymentType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Subscription subscription;

    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;


    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    private PaymentGateaway gateaway;

    private Long amount;
    private String  transactionId;
    private String gateawayPaymentId;
    private String gateawaySignature;

    private String description;

    private String failureReason;

    @CreationTimestamp
    private LocalDateTime initatedAt;

    private LocalDateTime completedAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @CreationTimestamp
    private LocalDateTime created;

}
