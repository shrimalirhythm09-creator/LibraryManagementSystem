package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.domain.PaymentGateaway;
import com.LibraryManagementSystem.domain.PaymentType;
import com.LibraryManagementSystem.dto.SubscriptionDto;
import com.LibraryManagementSystem.exception.SubscriptionException;
import com.LibraryManagementSystem.mapper.SubscriptionMapper;
import com.LibraryManagementSystem.model.Subscription;
import com.LibraryManagementSystem.model.SubscriptionPlan;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.SubscriptionPlanRepositary;
import com.LibraryManagementSystem.repositary.SubscriptionRepositary;
import com.LibraryManagementSystem.response.PaymentInitiateRequest;
import com.LibraryManagementSystem.response.PaymentInitiateResponse;
import com.LibraryManagementSystem.service.PaymentService;
import com.LibraryManagementSystem.service.SubscriptionService;
import com.LibraryManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionMapper subscriptionMapper;
    private final UserService userService;
    private final SubscriptionRepositary subscriptionRepositary;
    private final SubscriptionPlanRepositary subscriptionPlanRepositary;
    private final PaymentService paymentService;

    @Override
    public PaymentInitiateResponse subscibe(SubscriptionDto subscriptionDto) throws Exception {
        User user = userService.getCurrentUser();
        SubscriptionPlan plan = subscriptionPlanRepositary.findById(subscriptionDto.getPlanId())
                .orElseThrow(() -> new Exception("Plan not found"));

        Subscription subscription  = subscriptionMapper.toEntity(subscriptionDto,plan,user);
        subscription.setUser(user);
        subscription.initializeFromPlan();
        subscription.setIsActive(false);
        Subscription  savedSubscription =  subscriptionRepositary.save(subscription);

        PaymentInitiateRequest paymentInitiateRequest =
          PaymentInitiateRequest.builder()
                  .userId(user.getId())
                  .subscriptionId(savedSubscription.getId())
                  .paymentType(PaymentType.MEMBERSHIP)
                  .gateaway(PaymentGateaway.RAZORPAY)
                  .amount(Long.valueOf(subscription.getPrice()))
                  .description("Library Subscription : " + plan.getName())
                  .build();


        return paymentService.initiateRequest(paymentInitiateRequest);
    }

    @Override
    public SubscriptionDto getUsersActiveSubscription(Long userId) throws Exception {
        User user = userService.getCurrentUser();
        Subscription subscription = subscriptionRepositary.findActiveSubscriptionByUserId(user.getId(), LocalDate.now())
                .orElseThrow(() -> new SubscriptionException("no active subscription found")
                );

        return subscriptionMapper.toDto(subscription);
    }

    @Override
    public SubscriptionDto cancelSubscription(Long subscriptionId, String reason) throws SubscriptionException {
        Subscription subscription = subscriptionRepositary.findById(subscriptionId)
                .orElseThrow(() -> new SubscriptionException("subscription not found")
        );

        if (!subscription.getIsActive()){
            throw new SubscriptionException("Subscription is already inactive");
        }

        subscription.setIsActive(false);
        subscription.setCancelledAt(LocalDateTime.now());
        subscription.setCancelReason(reason != null ? reason : "Cancelled by user");

        subscription = subscriptionRepositary.save(subscription);

        return subscriptionMapper.toDto(subscription);
    }

    @Override
    public SubscriptionDto activateSubscription(Long subscriptionId, Long paymentId) throws SubscriptionException {

        Subscription subscription = subscriptionRepositary.findById(subscriptionId)
                .orElseThrow(() -> new SubscriptionException("subscription not found")
                );

        subscription.setIsActive(true);
        subscription = subscriptionRepositary.save(subscription);
        return subscriptionMapper.toDto(subscription);
    }

    @Override
    public List<SubscriptionDto> getAllSubsctiption(Pageable pageable) {
        List<Subscription> subscriptions = subscriptionRepositary.findAll();
        return  subscriptionMapper.toDtoList(subscriptions);
    }

    @Override
    public void deactivateExpiredSubscription() throws Exception {
        List<Subscription> expiredSubscription = subscriptionRepositary
                .findExpiredActiveSubscriptions(LocalDate.now());

        for (Subscription subscription : expiredSubscription){
            subscription.setIsActive(false);
            subscriptionRepositary.save(subscription);
        }
    }
}
