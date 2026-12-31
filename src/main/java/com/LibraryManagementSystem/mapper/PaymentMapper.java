package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.PaymentDto;
import com.LibraryManagementSystem.model.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public PaymentDto toDto(Payment payment) {

        if (payment == null) {
            return null;
        }

        PaymentDto dto = new PaymentDto();

        dto.setId(payment.getId());

        // User details
        if (payment.getUser() != null) {
            dto.setUserId(payment.getUser().getId());
            dto.setUserName(payment.getUser().getFullName());
            dto.setUserEmail(payment.getUser().getEmail());
        }

        // Subscription ID
        if (payment.getSubscription() != null) {
            dto.setSubscriptionId(payment.getSubscription().getId());
        }

        // Book Loan ID
//        if (payment.getBotBookLoan() != null) {
//            dto.setBookLoanId(payment.getBookLoan().getId());
//        }

        // Payment details
        dto.setPaymentType(payment.getPaymentType());
        dto.setPaymentStatus(payment.getPaymentStatus());
        dto.setGateaway(payment.getGateaway());
        dto.setAmount(payment.getAmount());

        dto.setTransactionId(payment.getTransactionId());
        dto.setGateawayPaymentId(payment.getGateawayPaymentId());
        dto.setGateawaySignature(payment.getGateawaySignature());

        dto.setDescription(payment.getDescription());
        dto.setFailureReason(payment.getFailureReason());

        // Timestamps
        dto.setInitatedAt(payment.getInitatedAt());
        dto.setCompletedAt(payment.getCompletedAt());
        dto.setUpdatedAt(payment.getUpdatedAt());
        dto.setCreated(payment.getCreated());

        return dto;
    }
}
