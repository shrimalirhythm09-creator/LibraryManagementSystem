package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.BookLoanDto;
import com.LibraryManagementSystem.model.BookLoan;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class BookLoanMapper {

    public BookLoanDto toDto(BookLoan bookLoan) {

        if (bookLoan == null) {
            return null;
        }

        BookLoanDto dto = new BookLoanDto();

        dto.setId(bookLoan.getId());
        dto.setUserId(bookLoan.getUser().getId());
        dto.setBookId(bookLoan.getBook().getId());
        dto.setLoanType(bookLoan.getLoanType());
        dto.setStatus(bookLoan.getStatus());
        dto.setCheckoutDate(bookLoan.getCheckoutDate());
        dto.setRemainingDays(ChronoUnit.DAYS.between(
                LocalDate.now(),
                bookLoan.getDueDate()
        ));
        dto.setReturnDate(bookLoan.getReturnDate());
        dto.setDueDate(bookLoan.getDueDate());
        dto.setRenewalCount(bookLoan.getRenewalCount());
        dto.setMaxRenewals(bookLoan.getMaxRenewals());
        dto.setNotes(bookLoan.getNotes());
        dto.setOverdueDays(bookLoan.getOverdueDays());
        dto.setCreatedAt(bookLoan.getCreatedAt());
        dto.setUpdatedAt(bookLoan.getUpdatedAt());

        return dto;
    }
}
