package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.dto.BookLoanDto;
import com.LibraryManagementSystem.request.BookLoanSearchRequest;
import com.LibraryManagementSystem.request.CheckinRequest;
import com.LibraryManagementSystem.request.CheckoutRequest;
import com.LibraryManagementSystem.request.RenewalRequest;
import com.LibraryManagementSystem.response.PageResponse;

import java.util.List;

public interface BookLoanService {

    BookLoanDto checkOutBook(CheckoutRequest request) throws Exception;
    BookLoanDto checkInBook(CheckinRequest request, String bookId) throws Exception;
    BookLoanDto checkoutBookForUser(Long userId,CheckoutRequest request) throws Exception;
    BookLoanDto renewCheckout(RenewalRequest renewalRequest) throws Exception;
    PageResponse<BookLoanDto> getMyBookLoans(BookLoanStatus status,int page,int size) throws Exception;
    PageResponse<BookLoanDto> getBookLoans(BookLoanSearchRequest request) throws Exception;
    int updateOverDueBookLoan();

}
