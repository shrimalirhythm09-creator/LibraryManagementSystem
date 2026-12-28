package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.SubscriptionPlanDto;

import java.util.List;

public interface SubscriptionPlanService {

    SubscriptionPlanDto createSubscription(SubscriptionPlanDto planDto) throws Exception;

    SubscriptionPlanDto updateSubscriptionPlan(Long id, SubscriptionPlanDto plandto) throws Exception;

    void deleteSubscriptionPlan(Long planId) throws Exception;
    List<SubscriptionPlanDto>getAllSubscriptionPlan();



}
