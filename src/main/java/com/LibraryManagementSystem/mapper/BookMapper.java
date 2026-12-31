package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.BookDto;
import com.LibraryManagementSystem.exception.BookException;
import com.LibraryManagementSystem.model.Book;
import com.LibraryManagementSystem.model.Genre;
import com.LibraryManagementSystem.repositary.GenreRepositary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final GenreRepositary genreRepositary;

    public BookDto toDto(Book book){
        if (book == null){
            return null;
        }

        BookDto  dto = BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .genreId(book.getGenre().getId())
                .genreCode(book.getGenre().getCode())
                .genreName(book.getGenre().getName())
                .publisher(book.getPublisher())
                .publishedDate(book.getPublishedDate())
                .language(book.getLanguage())
                .pages(book.getPages())
                .description(book.getDescription())
                .totalCopies(book.getTotalCopies())
                .availabeCopies(book.getAvailableCopies())
                .price(book.getPrice())
                .coverImageUrl(book.getCoverImageUrl())
                .createdAt(book.getCreatedAt())
                .updatedAt(book.getUpdatedAt())
                .active(book.getActive())
                .build();

        return dto;
    }


    public Book toEntity(BookDto dto) throws BookException {
        if (dto==null){
            return null;
        }

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setPublisher(dto.getPublisher());
        book.setPublishedDate(dto.getPublishedDate());
        book.setLanguage(dto.getLanguage());
        book.setPages(dto.getPages());
        if (dto.getGenreId() != null) {
            Genre genre = genreRepositary.findById(dto.getGenreId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Genre not found with id: " + dto.getGenreId()));
            book.setGenre(genre);
        }
        book.setDescription(dto.getDescription());
        book.setTotalCopies(dto.getTotalCopies());
        book.setAvailableCopies(dto.getAvailabeCopies());
        book.setPrice(dto.getPrice());
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setActive(true);

        return book;
    }

    public  void updateEntityFromDto(BookDto  bookDto,Book book){
        if (bookDto == null || book == null){
            return;
        }
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        if (bookDto.getGenreId() != null) {
            Genre genre = genreRepositary.findById(bookDto.getGenreId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Genre not found with id: " + bookDto.getGenreId()));
            book.setGenre(genre);
        }
        book.setPublisher(bookDto.getPublisher());
        book.setPublishedDate(bookDto.getPublishedDate());
        book.setLanguage(bookDto.getLanguage());
        book.setPages(bookDto.getPages());
        book.setDescription(bookDto.getDescription());
        book.setTotalCopies(bookDto.getTotalCopies());
        book.setAvailableCopies(bookDto.getAvailabeCopies());
        book.setPrice(bookDto.getPrice());
        book.setCoverImageUrl(bookDto.getCoverImageUrl());

        book.setActive(true);

    }

}
