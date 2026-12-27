package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.dto.SubscriptionPlanDto;
import com.LibraryManagementSystem.repositary.SubscriptionPlanRepositary;
import com.LibraryManagementSystem.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionPlanServiceImpl implements SubscriptionService {

    private final SubscriptionPlanRepositary subscriptionPlanRepositary;

    @Override
    public SubscriptionPlanDto createSubscription(SubscriptionPlanDto planDto) {
        return null;
    }

    @Override
    public SubscriptionPlanDto updateSubscriptionPlan(Long id, SubscriptionPlanDto plandto) {
        return null;
    }

    @Override
    public void deleteSubscriptionPlan(Long planId) {

    }

    @Override
    public List<SubscriptionPlanDto> getAllSubscriptionPlan() {
        return List.of();
    }
}
