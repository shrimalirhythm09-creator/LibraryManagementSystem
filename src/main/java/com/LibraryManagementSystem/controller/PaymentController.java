package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.dto.PaymentDto;
import com.LibraryManagementSystem.model.Payment;
import com.LibraryManagementSystem.request.PaymentVerifyRequest;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(
            @RequestBody PaymentVerifyRequest paymentVerifyRequest
            ) throws Exception {
        try {
            PaymentDto dto = paymentService.verifyPayment(paymentVerifyRequest);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
           return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                   .body(new ApiResponse(e.getMessage(),false));
        }
    }
    @GetMapping
    public ResponseEntity<?> getAllPayments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "created") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(paymentService.getALlPayments(pageable));
    }


}
