package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.exception.BookException;
import com.LibraryManagementSystem.mapper.BookMapper;
import com.LibraryManagementSystem.model.Book;
import com.LibraryManagementSystem.repositary.BookRepositary;
import com.LibraryManagementSystem.request.BookSearchRequest;
import com.LibraryManagementSystem.response.PageResponse;
import com.LibraryManagementSystem.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepositary bookRepositary;
    private final BookMapper bookMapper;


    @Override
    public BookDto createBook(BookDto bookDto) throws BookException {
        if(bookRepositary.existsByIsbn(bookDto.getIsbn())){
            throw new BookException("book with isbn "+bookDto.getIsbn()+ " already exists");
        }

        Book book = bookMapper.toEntity(bookDto);

        book.isAvailableCopiesIsValid();
        Book savedBook =   bookRepositary.save(book);

        return bookMapper.toDto(savedBook);
    }

    @Override
    public List<BookDto> createBooksBulk(List<BookDto> bookDtos) throws BookException {
        List<BookDto> createdBook = new ArrayList<>();
        for (BookDto bookDto : bookDtos){
           BookDto  book = createBook(bookDto);
           createdBook.add(book);
        }
        return createdBook;
    }

    @Override
    public BookDto getBookById(Long bookId) throws BookException {
      Book book =   bookRepositary.findById(bookId).orElseThrow(() ->
                new BookException("Book not Found"));
        return bookMapper.toDto(book);
    }

    @Override
    public BookDto getBookByISBN(String isbn) throws BookException {
        Book book =   bookRepositary.findByIsbn(isbn).orElseThrow(() ->
                new BookException("Book not Found"));
        return bookMapper.toDto(book);    }

    @Override
    public BookDto updateBook(Long bookId, BookDto bookDto) throws BookException {
        Book existingBook = bookRepositary.findById(bookId).orElseThrow(() ->
                new BookException("Book not found")
        );
        bookMapper.updateEntityFromDto(bookDto,existingBook);
        existingBook.isAvailableCopiesIsValid();
        Book savedBook = bookRepositary.save(existingBook);

        return bookMapper.toDto(savedBook);

    }

    @Override
    public void deleteBook(Long bookId) throws BookException {
        Book existingBook = bookRepositary.findById(bookId).orElseThrow(() ->
                new BookException("Book not found")
        );
        existingBook.setActive(false);
        bookRepositary.save(existingBook);
    }

    @Override
    public void hardDeleteBook(Long bookId) throws BookException {
        Book existingBook = bookRepositary.findById(bookId).orElseThrow(() ->
                new BookException("Book not found")
        );
        bookRepositary.delete(existingBook);
    }

    @Override
    public PageResponse<BookDto> searchBooksWithFilters(BookSearchRequest searchRequest) {
        Pageable pageable =  createPagagble(searchRequest.getPage(),
                searchRequest.getSize(),
                searchRequest.getSortBy(),
                searchRequest.getSortDirections());

        Page<Book> bookPage = bookRepositary.searchBookWithFilters(
                searchRequest.getSearchTerms(),
                searchRequest.getGenreId(),
                searchRequest.getAvailableOnly(),
                pageable
        );
        return convertToPageResponse(bookPage);
    }

    @Override
    public long getTotalActiveBooks(){
        return bookRepositary.countByActiveTrue();
    }

    @Override
    public long getTotalAvailableBooks() {
        return bookRepositary.countAvailableBooks();
    }

    private Pageable createPagagble(int page,int size,String sortBy,String sortDirection){
        size=Math.min(size,10);
        size=Math.max(size,1);

        Sort sort = sortDirection.equalsIgnoreCase("ASC")
                ?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        return PageRequest.of(page,size,sort);

    }

    private PageResponse<BookDto> convertToPageResponse(Page<Book> books){
        List<BookDto> bookDtos = books.getContent()
                .stream()
                .map(bookMapper :: toDto)
                .toList();

        return new PageResponse<>(bookDtos,
                books.getNumber(),
                books.getSize(),
                books.getTotalElements(),
                books.getTotalPages(),
                books.isLast(),
                books.isFirst(),
                books.isEmpty()
        );
    }
}
