package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.dto.SubscriptionPlanDto;
import com.LibraryManagementSystem.mapper.SubscriptionPlanMapper;
import com.LibraryManagementSystem.model.Subscription;
import com.LibraryManagementSystem.model.SubscriptionPlan;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.SubscriptionPlanRepositary;
import com.LibraryManagementSystem.service.SubscriptionPlanService;
import com.LibraryManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubscriptionPlanPlanServiceImpl implements SubscriptionPlanService {

    private final SubscriptionPlanRepositary subscriptionPlanRepositary;
    private final SubscriptionPlanMapper planMapper;
    private final UserService userService;

    @Override
    public SubscriptionPlanDto createSubscription(SubscriptionPlanDto planDto) throws Exception {
        if (subscriptionPlanRepositary.existsByPlanCode(planDto.getPlanCode())){
            throw new Exception("PlanCode already exists");
        }

        SubscriptionPlan plan = planMapper.toEntity(planDto);
        User currentUser = userService.getCurrentUser();
        plan.setCreatedBy(currentUser.getFullName());
        plan.setUpdatedBy(currentUser.getFullName());
        SubscriptionPlan savedPlan =  subscriptionPlanRepositary.save(plan);


        return  planMapper.toDto(savedPlan);

    }

    @Override
    public SubscriptionPlanDto updateSubscriptionPlan(Long planId, SubscriptionPlanDto plandto) throws Exception {
        SubscriptionPlan existingPlan = subscriptionPlanRepositary.findById(planId).orElseThrow(
                () -> new Exception("Plan not found")
        );
        planMapper.updateEntity(plandto, existingPlan);
        User currentUser = userService.getCurrentUser();
        existingPlan.setUpdatedBy(currentUser.getFullName());
        SubscriptionPlan updatedPlan = subscriptionPlanRepositary.save(existingPlan);
        return planMapper.toDto(updatedPlan);
    }

    @Override
    public void deleteSubscriptionPlan(Long planId) throws Exception {
        SubscriptionPlan existingPlan = subscriptionPlanRepositary.findById(planId).orElseThrow(
                () -> new Exception("Plan not found")
        );
        subscriptionPlanRepositary.delete(existingPlan);
    }

    @Override
    public List<SubscriptionPlanDto> getAllSubscriptionPlan() {
        List<SubscriptionPlan> planList = subscriptionPlanRepositary.findAll();

        return planList.stream()
                .map(planMapper :: toDto)
                .collect(Collectors.toList()
                );
    }

    @Override
    public SubscriptionPlan getSubscriptionByPlanCode(String subscriptionPlanCode) throws Exception {
       SubscriptionPlan plan =  subscriptionPlanRepositary.findByPlanCode(subscriptionPlanCode);

       if (plan == null){
           throw  new Exception("Plan not found");
       }
       return plan;
    }
}
