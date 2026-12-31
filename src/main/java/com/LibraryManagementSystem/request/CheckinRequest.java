package com.LibraryManagementSystem.request;

import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.model.BookLoan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckinRequest {

    private Long bookLoanId;

    private BookLoanStatus condition = BookLoanStatus.RETURNED;

    private String notes;
}
