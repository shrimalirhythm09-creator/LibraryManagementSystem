package com.LibraryManagementSystem.repositary;

import com.LibraryManagementSystem.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepositary extends JpaRepository<Payment,Long> {
}
