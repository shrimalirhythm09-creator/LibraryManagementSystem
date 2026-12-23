package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.dto.GenreDto;
import com.LibraryManagementSystem.exception.GenreException;
import com.LibraryManagementSystem.mapper.GenreMapper;
import com.LibraryManagementSystem.model.Genre;
import com.LibraryManagementSystem.repositary.GenreRepositary;
import com.LibraryManagementSystem.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private  final GenreRepositary  genreRepositary;
    private  final GenreMapper genreMapper;

    @Override
    public GenreDto createdGenre(GenreDto genreDto) {

        Genre genre = genreMapper.toEntity(genreDto);
        Genre savedGenre =  genreRepositary.save(genre);
        GenreDto dto = genreMapper.toDto(savedGenre);


        return dto;
    }

    @Override
    public List<GenreDto> getAllGenres() {
        return genreRepositary.findAll().stream()
                .map(genre -> genreMapper.toDto(genre))
                .collect(Collectors.toList()
                );
    }

    @Override
    public GenreDto getGenreById(Long genreId) throws GenreException {
       Genre genre =  genreRepositary.findById(genreId).orElseThrow(
               () -> new GenreException("genre not found")
       );
       return genreMapper.toDto(genre);
    }

    @Override
    public GenreDto updateGenre(Long genreId, GenreDto genreDto) throws GenreException {
        Genre existingGenre =  genreRepositary.findById(genreId).orElseThrow(
                () -> new GenreException("genre not found")
        );

        genreMapper.updateEntityFromDto(genreDto,existingGenre);
        Genre updatedGenre = genreRepositary.save(existingGenre);

      return genreMapper.toDto(updatedGenre);

    }

    @Override
    public GenreDto deleteGenre(Long genreId) throws GenreException {
        Genre existingGenre =  genreRepositary.findById(genreId).orElseThrow(
                () -> new GenreException("genre not found")
        );
        existingGenre.setActive(false);
        genreRepositary.save(existingGenre);
        return null;
    }

    @Override
    public GenreDto hardDeleteGenre(Long genreId) throws GenreException {
        Genre existingGenre =  genreRepositary.findById(genreId).orElseThrow(
                () -> new GenreException("genre not found")
        );
        genreRepositary.delete(existingGenre);
        return null;
    }

    @Override
    public List<GenreDto> getAllActiceGenresWithSubGenres() {
        List<Genre> topLevelGenre = genreRepositary
                .findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();
        return genreMapper.toDtoList(topLevelGenre);
    }

    @Override
    public List<GenreDto> getTopLevelGenres() {
        List<Genre> topLevelGenre = genreRepositary
                .findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();
        return genreMapper.toDtoList(topLevelGenre);
    }

    @Override
    public long getTotalActiveGenres() {
        return genreRepositary.countByActiveTrue();
    }

    @Override
    public long getBookCountByGenre(long genreId) {
        return 0;
    }


}
