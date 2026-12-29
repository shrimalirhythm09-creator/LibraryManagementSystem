package com.LibraryManagementSystem.response;

import com.LibraryManagementSystem.domain.PaymentGateaway;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentInitiateResponse {

    private Long paymentId;

    private String razorpayOrderId;

    private PaymentGateaway paymentGateaway;
    private String  transactionId;
    private Long amount;
    private String  currency;
    private String description;
    private String checkoutUrl;
    private String message;
    private boolean success;
}
