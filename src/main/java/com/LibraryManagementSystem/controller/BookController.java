package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.exception.BookException;
import com.LibraryManagementSystem.request.BookSearchRequest;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.response.PageResponse;
import com.LibraryManagementSystem.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.RequestScope;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/book")
public class BookController {

    private final BookService bookService;

    @PostMapping("/create")
    public ResponseEntity<BookDto> createBook(
            @Valid @RequestBody BookDto bookDto) throws BookException {
        BookDto createdBook = bookService.createBook(bookDto);
        return ResponseEntity.ok(createdBook);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<BookDto>> createBookInBulks(
            @Valid @RequestBody List<BookDto> bookDtos) throws BookException {
        List<BookDto> createdBooks = bookService.createBooksBulk(bookDtos);
        return ResponseEntity.ok(createdBooks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(
            @PathVariable Long id) throws BookException {
        BookDto bookDto = bookService.getBookById(id);
        return ResponseEntity.ok(bookDto);
    }

    @GetMapping
    public ResponseEntity<PageResponse<BookDto>> searchBooks(
            @RequestParam(required = false) Long genreId,
            @RequestParam(required = false,defaultValue = "false")  Boolean availableOnly,
            @RequestParam(defaultValue = "true") boolean activeOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDirection){


        BookSearchRequest searchRequest = new BookSearchRequest();
        searchRequest.setGenreId(genreId);
        searchRequest.setAvailableOnly(availableOnly);
        searchRequest.setPage(page);
        searchRequest.setSize(size);
        searchRequest.setSortBy(sortBy);
        searchRequest.setSortDirections(sortDirection);

        PageResponse<BookDto> books = bookService.searchBooksWithFilters(searchRequest);
        return ResponseEntity.ok(books);
    }


    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBook(
            @PathVariable Long id,
            @RequestBody BookDto bookDto
    ){
        try {
            BookDto updatedBook = bookService.updateBook(id,bookDto);
            return  ResponseEntity.ok(updatedBook);
        }catch (BookException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBook(
            @PathVariable Long id) throws BookException{
        bookService.deleteBook(id);
        return ResponseEntity.ok(new ApiResponse("Book Deleted Successfully",true));
    }

    @DeleteMapping("/{id}/permanent")
    public ResponseEntity<ApiResponse> hardDeleteBook(
            @PathVariable Long id) throws BookException{
        bookService.hardDeleteBook(id);
        return ResponseEntity.ok(new ApiResponse("Book Deleted Successfully",true));
    }

    @PostMapping("/search")
    public ResponseEntity<PageResponse<BookDto>> advancedSearch(
            @RequestBody BookSearchRequest searchRequest){
        PageResponse<BookDto> books = bookService.searchBooksWithFilters(searchRequest);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/stats")
    public ResponseEntity<BookStatsResponse> getBookStats(){
        long totalActive  = bookService.getTotalActiveBooks();
        long totalAvailable = bookService.getTotalAvailableBooks();

        BookStatsResponse stats = new BookStatsResponse(totalActive,totalAvailable);
        return ResponseEntity.ok(stats);
    }

    public static  class BookStatsResponse{

        public long totalActiveBooks;
        public long totalAvailableBooks;

        public BookStatsResponse(long totalActiveBooks,long totalAvailableBooks){
            this.totalActiveBooks = totalActiveBooks;
            this.totalAvailableBooks = totalAvailableBooks;
        }
    }

}
