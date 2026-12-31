package com.LibraryManagementSystem.dto;


import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.domainl.BookLoanType;
import com.LibraryManagementSystem.model.Book;
import com.LibraryManagementSystem.model.User;
import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookLoanDto {

    private Long id;
    private Long userId;
    private String userName;
    private String userEmail;
    private Long bookId;
    private String bookTitle;
    private String bookIsbn;
    private String bookAuthor;
    private String bookCoverImage;
    private Long remainingDays;
    private User user;
    private Book book;
    private BookLoanType loanType;
    private BookLoanStatus status;
    private LocalDate checkoutDate;
    private LocalDate returnDate;
    private LocalDate dueDate;
    private Integer renewalCount ;
    private  Integer maxRenewals;
    private BigDecimal fineAmount;
    private String notes;
    private Boolean isOverDue;
    private Integer overdueDays;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
