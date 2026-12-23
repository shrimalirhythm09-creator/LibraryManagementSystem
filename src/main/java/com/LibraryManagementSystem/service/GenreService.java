package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.GenreDto;
import com.LibraryManagementSystem.exception.GenreException;

import java.util.List;

public interface GenreService {

    GenreDto createdGenre(GenreDto genre);

    List<GenreDto> getAllGenres();

    GenreDto getGenreById(Long genreId) throws GenreException;

    GenreDto updateGenre(Long genreId,GenreDto genreDto) throws GenreException;

    GenreDto deleteGenre(Long genreId) throws GenreException;

    GenreDto hardDeleteGenre(Long genreId) throws GenreException;

    List<GenreDto> getAllActiceGenresWithSubGenres();

    List<GenreDto> getTopLevelGenres();

  //  Page<GenreDto> searchGenres(String searchTerm, Pageable pageable);

    long getTotalActiveGenres();

    long getBookCountByGenre(long genreId);
}
