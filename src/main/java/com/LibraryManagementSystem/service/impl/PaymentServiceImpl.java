package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.domain.PaymentStatus;
import com.LibraryManagementSystem.dto.PaymentDto;
import com.LibraryManagementSystem.model.Payment;
import com.LibraryManagementSystem.model.Subscription;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.PaymentRepositary;
import com.LibraryManagementSystem.repositary.SubscriptionRepositary;
import com.LibraryManagementSystem.repositary.UserRepositary;
import com.LibraryManagementSystem.request.PaymentVerifyRequest;
import com.LibraryManagementSystem.response.PaymentInitiateRequest;
import com.LibraryManagementSystem.response.PaymentInitiateResponse;
import com.LibraryManagementSystem.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final UserRepositary userRepositary;
    private final SubscriptionRepositary subscriptionRepositary;
    private final PaymentRepositary  paymentRepositary;

    @Override
    public PaymentInitiateResponse initiateRequest(PaymentInitiateRequest request) {

        // 1. Find user
        User user = userRepositary.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Find subscription
        Subscription subscription = subscriptionRepositary.findById(request.getSubscriptionId())
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        // 3. Create payment
        Payment payment = Payment.builder()
                .user(user)
                .subscription(subscription)
                .paymentType(request.getPaymentType())
                .paymentStatus(PaymentStatus.PENDING)
                .gateaway(request.getGateaway())
                .transactionId("TXN : "+ UUID.randomUUID())
                .amount(request.getAmount())
                .initatedAt(LocalDateTime.now())
                .description(request.getDescription())
                .build();

        // 4. Save payment
        Payment savedPayment = paymentRepositary.save(payment);

        // 5. Return response
        return PaymentInitiateResponse.builder()
                .paymentId(savedPayment.getId())
                .amount(savedPayment.getAmount())
                .description(savedPayment.getDescription())
                .build();
    }

    @Override
    public PaymentDto verifyPayment(PaymentVerifyRequest paymentVerifyRequest) {
        return null;
    }

    @Override
    public Page<PaymentDto> getALlPayments(Pageable pageable) {
        return null;
    }
}
