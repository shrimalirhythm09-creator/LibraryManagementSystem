package com.LibraryManagementSystem.response;

import com.LibraryManagementSystem.domain.PaymentGateaway;
import com.LibraryManagementSystem.domain.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentInitiateRequest {

    private Long userId;
    private PaymentGateaway gateaway;
    private PaymentType paymentType;
    private Long amount;
    private String currency = "INR";
    private String description;
    private Long fineId;
    private Long subscriptionId;
    private String successUrl;
    private String cancelUrl;


}
