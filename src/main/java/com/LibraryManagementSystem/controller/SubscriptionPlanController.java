package com.LibraryManagementSystem.controller;
import com.LibraryManagementSystem.dto.SubscriptionPlanDto;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.service.SubscriptionPlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscription-plans")
@RequiredArgsConstructor
public class SubscriptionPlanController {

    private final SubscriptionPlanService subscriptionService;


    @GetMapping
    public ResponseEntity<?> getAllSubscriptionPlans(){
        List<SubscriptionPlanDto> plans = subscriptionService.getAllSubscriptionPlan();
        return ResponseEntity.ok(plans);
    }

    @PostMapping("/admin/create")
    public ResponseEntity<SubscriptionPlanDto> createSubscriptionPlans(
            @Valid @RequestBody SubscriptionPlanDto subscriptionPlanDto
    ) throws Exception {
        SubscriptionPlanDto plans = subscriptionService.createSubscription(subscriptionPlanDto);
        return ResponseEntity.ok(plans);
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<SubscriptionPlanDto> updateSubscriptionPlans(
            @Valid @PathVariable Long id,
            @RequestBody SubscriptionPlanDto planDto
    ) throws Exception {
        SubscriptionPlanDto plans = subscriptionService.updateSubscriptionPlan(id,planDto);
        return ResponseEntity.ok(plans);
    }


    @DeleteMapping("/admin/delete")
    public ResponseEntity<ApiResponse> deleteSubscriptionPlans(
             @PathVariable Long id
    ) throws Exception {
        subscriptionService.deleteSubscriptionPlan(id);
        ApiResponse apiResponse = new ApiResponse("Plan deleted Successfully",true);
        return ResponseEntity.ok(apiResponse);
    }


}
