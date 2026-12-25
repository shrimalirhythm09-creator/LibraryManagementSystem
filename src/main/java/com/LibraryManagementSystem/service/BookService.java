package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.exception.BookException;
import com.LibraryManagementSystem.request.BookSearchRequest;
import com.LibraryManagementSystem.response.PageResponse;

import java.util.List;

public interface BookService {

    BookDto createBook(BookDto bookDto) throws BookException;
    List<BookDto>createBooksBulk(List<BookDto> bookDtos) throws BookException;
    BookDto getBookById(Long bookId) throws BookException;
    BookDto  getBookByISBN(String  isbn) throws BookException;
    BookDto updateBook(Long bookId,BookDto bookDto) throws BookException;
    void deleteBook(Long bookId) throws BookException;
    void hardDeleteBook(Long bookId) throws BookException;

    PageResponse<BookDto> searchBooksWithFilters(
            BookSearchRequest searchRequest
    );

    long getTotalActiveBooks();
    long getTotalAvailableBooks();
}
