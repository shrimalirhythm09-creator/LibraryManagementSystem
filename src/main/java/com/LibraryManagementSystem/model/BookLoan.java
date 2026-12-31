package com.LibraryManagementSystem.model;

import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.domainl.BookLoanType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class BookLoan {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @JoinColumn
    @ManyToOne
    private  Book book;


    private BookLoanType loanType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private BookLoanStatus status;

    @Column(nullable = false)
    private LocalDate checkoutDate;


    @Column(nullable = false)
    private LocalDate returnDate;

    @Column(nullable = false)
    private Integer renewalCount = 0;

    @Column(nullable = false)
    private  Integer maxRenewals = 2;

    @Column(length = 500)
    private String notes;


    @Column(nullable = false)
    private Boolean isOverDue = false;

    private LocalDate dueDate;

    @Column(nullable = false)
    private Integer overdueDays = 0;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public boolean isActive(){
        return status==BookLoanStatus.CHECK_OUT
                ||
                status==BookLoanStatus.OVERDUE;
    }

    public boolean canRenew(){
        return status == BookLoanStatus.CHECK_OUT
                && !isOverDue
                && renewalCount<maxRenewals;
    }
}
