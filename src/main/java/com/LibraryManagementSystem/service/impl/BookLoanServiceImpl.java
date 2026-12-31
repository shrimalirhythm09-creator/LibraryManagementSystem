package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.domainl.BookLoanType;
import com.LibraryManagementSystem.dto.BookLoanDto;
import com.LibraryManagementSystem.dto.SubscriptionDto;
import com.LibraryManagementSystem.exception.BookException;
import com.LibraryManagementSystem.mapper.BookLoanMapper;
import com.LibraryManagementSystem.model.Book;
import com.LibraryManagementSystem.model.BookLoan;
import com.LibraryManagementSystem.model.Subscription;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.BookLoanRepositary;
import com.LibraryManagementSystem.repositary.BookRepositary;
import com.LibraryManagementSystem.request.BookLoanSearchRequest;
import com.LibraryManagementSystem.request.CheckinRequest;
import com.LibraryManagementSystem.request.CheckoutRequest;
import com.LibraryManagementSystem.request.RenewalRequest;
import com.LibraryManagementSystem.response.PageResponse;
import com.LibraryManagementSystem.service.BookLoanService;
import com.LibraryManagementSystem.service.SubscriptionService;
import com.LibraryManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookLoanServiceImpl implements BookLoanService {

    private final BookLoanRepositary bookLoanRepositary;
    private final UserService userService;
    private final SubscriptionService subscriptionService;
    private final BookRepositary bookRepositary;
    private final BookLoanMapper bookLoanMapper;


    @Override
    public BookLoanDto checkOutBook(CheckoutRequest request)
            throws Exception {
      User user = userService.getCurrentUser();
        return checkoutBookForUser(user.getId(),request);
    }

    @Override
    public BookLoanDto checkInBook(CheckinRequest request, String bookId)
            throws Exception {
        BookLoan bookLoan = bookLoanRepositary.findById(request.getBookLoanId())
                .orElseThrow(() ->new Exception("bookloan not found"));

        if (!bookLoan.isActive()){
            throw new BookException("book loan is not active");
        }
        bookLoan.setReturnDate(LocalDate.now());
        BookLoanStatus condition = request.getCondition();
        if (condition == null) {
            condition = BookLoanStatus.RETURNED;
        }
        bookLoan.setStatus(condition);

        return null;
    }

    @Override
    public BookLoanDto checkoutBookForUser(Long userId, CheckoutRequest request)
            throws Exception {
        User user = userService.findById(userId);

        SubscriptionDto subscription = subscriptionService
                .getUsersActiveSubscription(user.getId());

        Book book = bookRepositary.findById(request.getBookId())
                .orElseThrow(() -> new BookException("book not found with id " + request.getBookId()));

        if (!book.getActive()){
            throw new BookException("book is not verified");
        }
        if (book.getAvailableCopies() <= 0){
            throw new BookException("book not available");
        }

        if (bookLoanRepositary.hasActiveCheckout(userId,book.getId())){
            throw new BookException("book already has active checkout");
        }

      long activeCheckout =bookLoanRepositary.countActiveBookLoansByUser(userId);
        int maxBooksAllowed  = subscription.getMaxBooksAllowed();

        if (activeCheckout>=maxBooksAllowed){
            throw new Exception("You have reached your maximum number of books  allowed");
        }

        long overDueCount = bookLoanRepositary.countOverdueBookLoanByUser(userId);

        if (overDueCount>0){
            throw  new Exception("first return old overdue book!");
        }


        BookLoan bookLoan = BookLoan.builder()
                .id(userId)
                .user(user)
                .book(book)
                .loanType(BookLoanType.CHECKOUT)
                .status(BookLoanStatus.CHECK_OUT)
                .checkoutDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(request.getCheckoutDates()))
                .renewalCount(0)
                .maxRenewals(2)
                .notes(request.getNotes())
                .isOverDue(false)
                .overdueDays(0)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        book.setAvailableCopies(book.getAvailableCopies()-1);
        bookRepositary.save(book);

        BookLoan savedBookLoan = bookLoanRepositary.save(bookLoan);
        return bookLoanMapper.toDto(savedBookLoan);
    }

    @Override
    public BookLoanDto renewCheckout(RenewalRequest renewalRequest) {
        return null;
    }

    @Override
    public PageResponse<BookLoanDto> getMyBookLoans(BookLoanStatus status, int page, int size) {
        return null;
    }

    @Override
    public PageResponse<BookLoanDto> getBookLoans(BookLoanSearchRequest request) {
        return null;
    }

    @Override
    public int updateOverDueBookLoan() {
        return 0;
    }
}
