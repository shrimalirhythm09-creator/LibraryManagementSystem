package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.SubscriptionDto;
import com.LibraryManagementSystem.exception.SubscriptionException;
import com.LibraryManagementSystem.response.PaymentInitiateResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SubscriptionService {

    PaymentInitiateResponse subscibe(SubscriptionDto  subscriptionDto) throws Exception;
    SubscriptionDto getUsersActiveSubscription(Long userId) throws Exception;

    SubscriptionDto cancelSubscription(Long subscriptionId,String reason) throws SubscriptionException;
    SubscriptionDto  activateSubscription(Long subscriptionId,Long paymentId) throws SubscriptionException;
    List<SubscriptionDto> getAllSubsctiption(Pageable pageable);

    void deactivateExpiredSubscription() throws  Exception;
}
