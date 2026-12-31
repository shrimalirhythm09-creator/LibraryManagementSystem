package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.dto.SubscriptionDto;
import com.LibraryManagementSystem.exception.SubscriptionException;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.response.PaymentInitiateResponse;
import com.LibraryManagementSystem.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/subscription")
public class SubscriptionController {

    private final SubscriptionService  subscriptionService;


    @PostMapping("/subscribe")
    public ResponseEntity<?> subscribe(
            @RequestBody SubscriptionDto subscriptionDto
            )throws Exception{
        PaymentInitiateResponse dto  = subscriptionService.subscibe(subscriptionDto);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/user/active")
    public ResponseEntity<?> getUserActiveSubscription(
            @RequestParam(required = false) Long userId
    ) throws Exception {
        SubscriptionDto dto  = subscriptionService.getUsersActiveSubscription(userId);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/admin")
    public ResponseEntity<?> getAllSubscription(){
        int page = 0;
        int  size  =  10;
        Pageable  pageable = PageRequest.of(page,size);
        List<SubscriptionDto> dto  = subscriptionService.getAllSubsctiption(pageable);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/admin/deactivate-expired")
    public ResponseEntity<?> deactivateExpiredSubscription() throws Exception {
        subscriptionService.deactivateExpiredSubscription();
        ApiResponse apiResponse = new ApiResponse("task done",true);
        return ResponseEntity.ok(apiResponse);
    }


    @PostMapping("/cancel/{subscriptionId}")
    public ResponseEntity<?> cancelSubscription(
            @PathVariable Long subscriptionId,
            @RequestParam(required = false) String reason
    ) throws Exception {
       SubscriptionDto subscriptionDto =  subscriptionService.cancelSubscription(subscriptionId,reason);
        return ResponseEntity.ok(subscriptionDto);
    }


    @PostMapping("/activate")
    public ResponseEntity<?> activateSubscription(
            @RequestParam Long subscriptionId,
            @RequestParam Long paymentId
    ) throws SubscriptionException {
        SubscriptionDto subscriptionDto =  subscriptionService.activateSubscription(subscriptionId,paymentId);
        return ResponseEntity.ok(subscriptionDto);
    }




}
