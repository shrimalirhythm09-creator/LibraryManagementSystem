package com.LibraryManagementSystem;

import com.LibraryManagementSystem.exception.GenreException;
import com.LibraryManagementSystem.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(com.LibraryManagementSystem.exception.SubscriptionException.class)
    public ResponseEntity<ApiResponse> handleSubscriptionException(
            com.LibraryManagementSystem.exception.SubscriptionException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse(e.getMessage(),false));
    }

    @ExceptionHandler(com.LibraryManagementSystem.exception.BookException.class)
    public ResponseEntity<ApiResponse> handleBookException(
            com.LibraryManagementSystem.exception.BookException e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse(e.getMessage(),false));
    }

    @ExceptionHandler(GenreException.class)
    public ResponseEntity<ApiResponse> handleGenreException(GenreException e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse(e.getMessage(),false));
    }
}
