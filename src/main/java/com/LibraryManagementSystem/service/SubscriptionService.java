package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.SubscriptionPlanDto;
import com.LibraryManagementSystem.model.SubscriptionPlan;

import java.util.List;

public interface SubscriptionService {

    SubscriptionPlanDto createSubscription(SubscriptionPlanDto planDto);

    SubscriptionPlanDto updateSubscriptionPlan(Long id, SubscriptionPlanDto plandto);

    void deleteSubscriptionPlan(Long planId);
    List<SubscriptionPlanDto>getAllSubscriptionPlan();



}
