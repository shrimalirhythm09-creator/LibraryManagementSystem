package com.LibraryManagementSystem.repositary;

import com.LibraryManagementSystem.domain.BookLoanStatus;
import com.LibraryManagementSystem.model.BookLoan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface BookLoanRepositary extends JpaRepository<BookLoan,Long> {


    Page<BookLoan> findByUserId(Long userId, Pageable pageable);
    Page<BookLoan> findByStatusAndUser( BookLoanStatus status,Long userId,Pageable pageable);
    Page<BookLoan> findByStatus(BookLoanStatus status, Pageable pageable);

    @Query("""
    SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END
    FROM BookLoan c
    WHERE c.user.id = :userId
      AND c.book.id = :bookId
      AND c.status = 'CHECKED_OUT'OR
      b.status = 'OVERDUE'
""")
    boolean hasActiveCheckout(
            @Param("userId") Long userId,
            @Param("bookId") Long bookId
    );

    @Query("""
    SELECT COUNT(b)
    FROM BookLoan b
    WHERE b.user.id = :userId
      AND b.status = 'CHECKED_OUT' OR
      b.status = 'OVERDUE'
""")
    long countActiveBookLoansByUser(
            @Param("userId") Long userId
    );



    @Query("""
    SELECT COUNT(b)
    FROM BookLoan b
    WHERE b.user.id = :userId
      AND b.status = 'OVERDUE'
""")
    long countOverdueBookLoanByUser(
            @Param("userId") Long userId);


    @Query("""
        SELECT b FROM BookLoan b
        WHERE b.dueDate < :currentDate
       AND b.status = 'CHECKED_OUT' OR
      b.status = 'OVERDUE'
      """)
    Page<BookLoan> findOverDueBookLoans(
            @Param("currentDate") LocalDate currentDate,
            Pageable pageable
    );

    Page<BookLoan> findByBookId(Long bookId, Pageable pageable);

    @Query("""
        SELECT b FROM BookLoan b
        WHERE b.createdAt BETWEEN :startDate AND :endDate
        """)
    Page<BookLoan> findBookLoansByDateRange(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable
    );}
