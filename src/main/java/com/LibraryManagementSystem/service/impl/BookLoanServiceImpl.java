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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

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

        bookLoan.setNotes("book returned by user");

        bookLoan.setOverdueDays(0);
        bookLoan.setIsOverDue(false);

        if (condition!=BookLoanStatus.LOST){
            Book book = bookLoan.getBook();
            book.setAvailableCopies(book.getAvailableCopies()+1);
            bookRepositary.save(book);
        }

        BookLoan savedBookLoan = bookLoanRepositary.save(bookLoan);
        return bookLoanMapper.toDto(savedBookLoan);
    }


    @Override
    public BookLoanDto checkoutBookForUser(Long userId, CheckoutRequest request)
            throws Exception {

        User user = userService.findById(userId);

        SubscriptionDto subscription = subscriptionService
                .getUsersActiveSubscription(user.getId());

        Book book = bookRepositary.findById(request.getBookId())
                .orElseThrow(() -> new BookException(
                        "book not found with id " + request.getBookId()));

        if (!book.getActive()) {
            throw new BookException("book is not verified");
        }

        // Check available copies safely
        Integer availableCopies = book.getAvailableCopies();

        if (availableCopies == null || availableCopies <= 0) {
            throw new BookException("book not available");
        }

        if (bookLoanRepositary.hasActiveCheckout(userId, book.getId())) {
            throw new BookException("book already has active checkout");
        }

        long activeCheckout =
                bookLoanRepositary.countActiveBookLoansByUser(userId);

        int maxBooksAllowed = subscription.getMaxBooksAllowed();

        if (activeCheckout >= maxBooksAllowed) {
            throw new Exception(
                    "You have reached your maximum number of books allowed");
        }

        long overDueCount =
                bookLoanRepositary.countOverdueBookLoanByUser(userId);

        if (overDueCount > 0) {
            throw new Exception("First return old overdue book!");
        }

        BookLoan bookLoan = BookLoan.builder()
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

        book.setAvailableCopies(availableCopies - 1);
        bookRepositary.save(book);

        BookLoan savedBookLoan = bookLoanRepositary.save(bookLoan);

        return bookLoanMapper.toDto(savedBookLoan);
    }


    @Override
    public BookLoanDto renewCheckout(RenewalRequest renewalRequest) throws Exception {
        BookLoan bookLoan = bookLoanRepositary.findById(renewalRequest.getBookLoanId())
                .orElseThrow(() ->new Exception("bookloan not found"));

        if (!bookLoan.canRenew()){
            throw  new BookException("book cannot be renewed");
        }
        bookLoan.setDueDate(bookLoan.getDueDate()
                .plusDays(renewalRequest.getExtensionDays()));

        bookLoan.setRenewalCount(bookLoan.getRenewalCount()+1);
        bookLoan.setNotes("book renewed by the user");


        BookLoan savedBookLoan = bookLoanRepositary.save(bookLoan);

        return bookLoanMapper.toDto(savedBookLoan);
    }

    @Override
    public PageResponse<BookLoanDto> getMyBookLoans(BookLoanStatus status, int page, int size)
            throws Exception {
        User currentUser = userService.getCurrentUser();
        Page<BookLoan> bookLoans;
        if (status!=null){
            Pageable pageable = PageRequest.of(page, size, Sort.by("dueDate").ascending());

          bookLoans = bookLoanRepositary.findByStatusAndUser(
                    status,
                    currentUser.getId(),
                    pageable
            );
        }else{
            Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
             bookLoans = bookLoanRepositary.findByUserId(currentUser.getId(),pageable);

        }

        return convertToPageResponse(bookLoans);
    }

    @Override
    public PageResponse<BookLoanDto> getBookLoans(
            BookLoanSearchRequest request) throws Exception {

        Pageable pageable = createPagable(
                request.getPage(),
                request.getSize(),
                request.getSortBy(),
                request.getSortDirection()
        );

        Page<BookLoan> bookLoans;

        if (Boolean.TRUE.equals(request.getOverdueOnly())) {

            bookLoans = bookLoanRepositary.findOverDueBookLoans(
                    LocalDate.now(),
                    pageable
            );

        } else if (request.getBookId() != null) {

            bookLoans = bookLoanRepositary.findByBookId(
                    request.getBookId(),
                    pageable
            );

        } else if (request.getStatus() != null) {

            bookLoans = bookLoanRepositary.findByStatus(
                    request.getStatus(),
                    pageable
            );

        } else if (request.getStartDate() != null
                && request.getEndDate() != null) {

            bookLoans = bookLoanRepositary.findBookLoansByDateRange(
                    request.getStartDate(),
                    request.getEndDate(),
                    pageable
            );

        } else {

            bookLoans = bookLoanRepositary.findAll(pageable);
        }

        return convertToPageResponse(bookLoans);
    }

    @Override
    public int updateOverDueBookLoan() {
        Pageable pageable = PageRequest.of(0, 1000);

        Page<BookLoan> overDuePage = bookLoanRepositary.findOverDueBookLoans(
                LocalDate.now(),
                pageable
        );

        int updateCount = 0;
        for (BookLoan bookLoan : overDuePage.getContent()) {
            if (bookLoan.getStatus() == BookLoanStatus.CHECK_OUT) {
                bookLoan.setStatus(BookLoanStatus.OVERDUE);
                bookLoan.setIsOverDue(true);
            }
//            int overdueDays = fineCalculationService.calculateOverDuesDate(
//                    bookLoan.getDueDate(),LocalDate.now()
//            );
//            bookLoan.setOverdueDays(overdueDays);

            int overdueDays = calculateOverdueDays(
                    bookLoan.getDueDate(),
                    LocalDate.now()
            );


            bookLoanRepositary.save(bookLoan);
            updateCount++;

        }
        return updateCount;
    }

    private Pageable createPagable(
            int page,int size,String sortBy,String sortDirections
    ){
        size = Math.min(size,100);
        size= Math.max(size,1);

        Sort sort = sortDirections.equalsIgnoreCase("ASC")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        return PageRequest.of(page,size,sort);
    }

    private PageResponse<BookLoanDto> convertToPageResponse(Page<BookLoan> bookLoanPage){
        List<BookLoanDto> bookLoanDtos = bookLoanPage.getContent()
                .stream()
                .map(bookLoanMapper::toDto)
                .collect(Collectors.toList());

        return new PageResponse<>(
                bookLoanDtos,
                bookLoanPage.getNumber(),
                bookLoanPage.getSize(),
                bookLoanPage.getTotalElements(),
                bookLoanPage.getTotalPages(),
                bookLoanPage.isLast(),
                bookLoanPage.isFirst(),
                bookLoanPage.isEmpty()
        );
    }

    public int calculateOverdueDays(LocalDate dueDate,LocalDate today){
        if (today.isBefore(dueDate) || today.isEqual(dueDate)){
            return 0;
        }
        return (int) ChronoUnit.DAYS.between(dueDate,today);
    }
}
