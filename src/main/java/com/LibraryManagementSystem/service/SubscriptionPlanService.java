package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.SubscriptionPlanDto;
import com.LibraryManagementSystem.model.SubscriptionPlan;

import java.util.List;

public interface SubscriptionPlanService {

    SubscriptionPlanDto createSubscription(SubscriptionPlanDto planDto) throws Exception;

    SubscriptionPlanDto updateSubscriptionPlan(Long id, SubscriptionPlanDto plandto) throws Exception;

    void deleteSubscriptionPlan(Long planId) throws Exception;
    List<SubscriptionPlanDto>getAllSubscriptionPlan();

     SubscriptionPlan getSubscriptionByPlanCode(String subscriptionPlanCode) throws Exception;

}
