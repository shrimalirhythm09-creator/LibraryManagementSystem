package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.dto.BookLoanDto;
import com.LibraryManagementSystem.request.BookLoanSearchRequest;
import com.LibraryManagementSystem.request.CheckinRequest;
import com.LibraryManagementSystem.request.CheckoutRequest;
import com.LibraryManagementSystem.request.RenewalRequest;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.response.PageResponse;
import com.LibraryManagementSystem.service.BookLoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/book-loans")
@RequiredArgsConstructor
public class BookLoanController {

    private final BookLoanService bookLoanService;

    // User: Checkout a book
    @PostMapping("/checkout")
    public ResponseEntity<BookLoanDto> checkOutBook(
           @Valid @RequestBody CheckoutRequest request
    ) throws Exception {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookLoanService.checkOutBook(request));
    }

    // User: Return a book
    @PostMapping("/checkin/{bookId}")
    public ResponseEntity<BookLoanDto> checkInBook(
            @RequestBody CheckinRequest request,
            @PathVariable String bookId
    ) throws Exception {

        return ResponseEntity.ok(
                bookLoanService.checkInBook(request, bookId)
        );
    }

    // Admin: Checkout a book for a particular user
    @PostMapping("/admin/checkout/{userId}")
    public ResponseEntity<BookLoanDto> checkoutBookForUser(
            @PathVariable Long userId,
            @RequestBody CheckoutRequest request
    ) throws Exception {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookLoanService.checkoutBookForUser(userId, request));
    }

    // User: Renew a book loan
    @PostMapping("/renew")
    public ResponseEntity<BookLoanDto> renewCheckout(
            @RequestBody RenewalRequest request
    ) throws Exception {

        return ResponseEntity.ok(
                bookLoanService.renewCheckout(request)
        );
    }

    // User: Get my book loans
    @GetMapping("/my")
    public ResponseEntity<PageResponse<BookLoanDto>> getMyBookLoans(
            @RequestParam(required = false) BookLoanStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) throws Exception {

        return ResponseEntity.ok(
                bookLoanService.getMyBookLoans(status, page, size)
        );
    }

    // Admin: Search all book loans
    @GetMapping("/admin/search")
    public ResponseEntity<PageResponse<BookLoanDto>> getBookLoans(
            @ModelAttribute BookLoanSearchRequest request
    ) throws Exception {

        return ResponseEntity.ok(
                bookLoanService.getBookLoans(request)
        );
    }

    // Admin: Update overdue book loans
    @PutMapping("/admin/update-overdue")
    public ResponseEntity<?> updateOverDueBookLoan() {

        int updateCount  = bookLoanService.updateOverDueBookLoan();
        return ResponseEntity.ok(
               new ApiResponse("overdue bookloans are updated",true)
        );
    }
}
