package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.repositary.BookRepositary;
import com.LibraryManagementSystem.request.BookSearchRequest;
import com.LibraryManagementSystem.response.PageResponse;
import com.LibraryManagementSystem.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepositary bookRepositary;


    @Override
    public BookDto createBook(BookDto bookDto) {
        return null;
    }

    @Override
    public List<BookDto> createBooksBulk() {
        return List.of();
    }

    @Override
    public BookDto getBookById(Long bookId) {
        return null;
    }

    @Override
    public BookDto getBookByISBN(String isbn) {
        return null;
    }

    @Override
    public BookDto updateBook(Long bookId, BookDto bookDto) {
        return null;
    }

    @Override
    public void deleteBook(Long bookId) {

    }

    @Override
    public void hardDeleteBook(Long bookId) {

    }

    @Override
    public PageResponse<BookDto> searchBooksWithFilters(BookSearchRequest searchRequest) {
        return null;
    }

    @Override
    public long getTotalActiveBooks() {
        return 0;
    }

    @Override
    public long getTotalAvailableBooks() {
        return 0;
    }
}
