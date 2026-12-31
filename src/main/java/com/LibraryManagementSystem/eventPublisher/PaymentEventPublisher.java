package com.LibraryManagementSystem.eventPublisher;

import com.LibraryManagementSystem.model.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentEventPublisher {

    private final ApplicationEventPublisher publisher;

    public void publishPaymentSuccessEvent(Payment payment){
        publisher.publishEvent(payment);
    }
}
