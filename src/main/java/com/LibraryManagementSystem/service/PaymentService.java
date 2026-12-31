package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.PaymentDto;
import com.LibraryManagementSystem.request.PaymentVerifyRequest;
import com.LibraryManagementSystem.response.PaymentInitiateRequest;
import com.LibraryManagementSystem.response.PaymentInitiateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {

    PaymentInitiateResponse initiateRequest(PaymentInitiateRequest request);
    PaymentDto verifyPayment(PaymentVerifyRequest paymentVerifyRequest) throws Exception;
    Page<PaymentDto> getALlPayments(Pageable pageable);

}
