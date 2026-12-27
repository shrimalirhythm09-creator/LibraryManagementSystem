package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.exception.BookException;
import com.LibraryManagementSystem.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/admin/book")
@RequiredArgsConstructor
public class AdminBookController{

    private final BookService bookService;

    @PostMapping()
    public ResponseEntity<BookDto> createBook(
            @Valid @RequestBody BookDto bookDto) throws BookException {
        BookDto createdBook = bookService.createBook(bookDto);
        return ResponseEntity.ok(createdBook);
    }

}
