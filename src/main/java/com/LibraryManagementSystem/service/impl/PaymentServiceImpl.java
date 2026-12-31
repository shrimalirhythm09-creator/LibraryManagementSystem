package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.domain.PaymentGateaway;
import com.LibraryManagementSystem.domain.PaymentStatus;
import com.LibraryManagementSystem.dto.PaymentDto;
import com.LibraryManagementSystem.eventPublisher.PaymentEventPublisher;
import com.LibraryManagementSystem.mapper.PaymentMapper;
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
import com.LibraryManagementSystem.service.gateaway.RazorpayService;
import com.LibraryManagementSystem.service.response.PaymentLinkResponse;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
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
    private final RazorpayService razorpayService;
    private final PaymentMapper paymentMapper;
    private final PaymentEventPublisher paymentEventPublisher;

    @Override
    public PaymentInitiateResponse initiateRequest(PaymentInitiateRequest request) {

        // 1. Find user
        User user = userRepositary.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Find subscription
        Subscription subscription = subscriptionRepositary.findById(request.getSubscriptionId())
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        // 3. Create payment
        Payment savedPayment = Payment.builder()
                .user(user)
                .subscription(subscription)
                .paymentType(request.getPaymentType())
                .paymentStatus(PaymentStatus.PENDING)
                .gateaway(request.getGateaway())
                .transactionId("TXN : " + UUID.randomUUID())
                .amount(request.getAmount())
                .initatedAt(LocalDateTime.now())
                .description(request.getDescription())
                .build();

        savedPayment = paymentRepositary.save(savedPayment);

        // 4. Save payment
        PaymentLinkResponse paymentLinkResponse = null;

        if (request.getGateaway() == PaymentGateaway.RAZORPAY) {
            paymentLinkResponse =
                    razorpayService.createPaymentLink(user, savedPayment);
        }

          PaymentInitiateResponse response = PaymentInitiateResponse.builder()
                .paymentId(savedPayment.getId())
                .transactionId(paymentLinkResponse != null
                        ? paymentLinkResponse.getPayment_link_id()
                        : savedPayment.getTransactionId())
                .paymentGateaway(savedPayment.getGateaway())
                .amount(savedPayment.getAmount())
                .description(savedPayment.getDescription())
                .checkoutUrl(paymentLinkResponse != null
                        ? paymentLinkResponse.getPayment_link_url()
                        : null)
                .message("Payment initiated successfully")
                .success(true)
                .build();

         savedPayment.setGateawayPaymentId(paymentLinkResponse.getPayment_link_id());
         savedPayment.setPaymentStatus(PaymentStatus.PROCESSING);
         paymentRepositary.save(savedPayment);


         return response;



    }
    @Override
    public PaymentDto verifyPayment(PaymentVerifyRequest paymentVerifyRequest) throws Exception {

        JSONObject paymentDetails  = razorpayService.fetchPaymentDetails(
                paymentVerifyRequest.getRazorpayPaymentId()
        );

        JSONObject notes = paymentDetails.getJSONObject("notes");

        Long paymentId = Long.parseLong(notes.optString("payment_id"));

        Payment payment = paymentRepositary.findById(paymentId).get();

        boolean isValid = razorpayService.isValidPayment(paymentVerifyRequest.getRazorpayPaymentId());
        if (PaymentGateaway.RAZORPAY == payment.getGateaway()){
            if (isValid){
                payment.setGateawayPaymentId(paymentVerifyRequest.getRazorpayPaymentId());

            }

        }
        if (isValid){
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            payment.setCompletedAt(LocalDateTime.now());
         payment =   paymentRepositary.save(payment);


         paymentEventPublisher.publishPaymentSuccessEvent(payment);
        }
        return paymentMapper.toDto(payment);

    }

    @Override
    public Page<PaymentDto> getALlPayments(Pageable pageable) {
        Page<Payment> payments = paymentRepositary.findAll(pageable);
        return payments.map(paymentMapper :: toDto);
    }
}
