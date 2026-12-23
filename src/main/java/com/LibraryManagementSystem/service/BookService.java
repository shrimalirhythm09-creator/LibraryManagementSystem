package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.request.BookSearchRequest;
import com.LibraryManagementSystem.response.PageResponse;

import java.util.List;

public interface BookService {

    BookDto createBook(BookDto bookDto);
    List<BookDto>createBooksBulk();
    BookDto getBookById(Long bookId);
    BookDto  getBookByISBN(String  isbn);
    BookDto updateBook(Long bookId,BookDto bookDto);
    void deleteBook(Long bookId);
    void hardDeleteBook(Long bookId);

    PageResponse<BookDto> searchBooksWithFilters(
            BookSearchRequest searchRequest
    );

    long getTotalActiveBooks();
    long getTotalAvailableBooks();
}
