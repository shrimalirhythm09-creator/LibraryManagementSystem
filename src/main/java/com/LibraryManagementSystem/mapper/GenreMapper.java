package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.GenreDto;
import com.LibraryManagementSystem.model.Genre;
import com.LibraryManagementSystem.repositary.GenreRepositary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class GenreMapper {

    private final GenreRepositary genreRepositary;

    public  GenreDto toDto(Genre savedGenre){
        if (savedGenre == null){
            return null;
        }

        GenreDto dto = GenreDto.builder()
                .id(savedGenre.getId())
                .code(savedGenre.getCode())
                .name(savedGenre.getName())
                .description(savedGenre.getDescription())
                .displayOrder(savedGenre.getDisplayOrder())
                .active(savedGenre.getActive())
                .createdAt(savedGenre.getCreatedAt())
                .updatedAt(savedGenre.getUpdatedAt())
                .build();


        if (savedGenre.getParentGenre() != null){
            dto.setParentGenreId(savedGenre.getParentGenre().getId());
            dto.setParentGenreNeme(savedGenre.getParentGenre().getName());
        }

        if (savedGenre.getSubGenres()!=null && !savedGenre.getSubGenres().isEmpty()) {
            dto.setSubGenre(savedGenre.getSubGenres()
                    .stream()
                    .filter(subGenre -> subGenre.getActive())
                    .map(subGenre -> toDto(subGenre))
                    .collect(Collectors.toList())
            );
        }

        return dto;
    }

    public Genre toEntity(GenreDto genreDto){
        if (genreDto == null){
            return null;
        }

        Genre genre = Genre.builder()
                .code(genreDto.getCode())
                .name(genreDto.getName())
                .description(genreDto.getDescription())
                .displayOrder(genreDto.getDisplayOrder())
                .active(true)
                .build();

        if (genreDto.getParentGenreId() != null){
             genreRepositary.findById(genreDto.getParentGenreId())
                    .ifPresent(genre :: setParentGenre);

        }
        return genre;
    }

    public void updateEntityFromDto(GenreDto genreDto,Genre genre){
        if (genreDto == null || genre == null){
            return;
        }
        genre.setCode(genreDto.getCode());
        genre.setName(genreDto.getName());
        genre.setDescription(genreDto.getDescription());
        genre.setDisplayOrder(genreDto.getDisplayOrder() != null ? genreDto.getDisplayOrder() : 0);

        if (genreDto.getActive() != null){
            genre.setActive(genreDto.getActive());
        }

        if (genreDto.getParentGenreId() != null){
            genreRepositary.findById(genreDto.getParentGenreId())
                    .ifPresent(genre :: setParentGenre);
        }
    }


    public List<GenreDto> toDtoList(List<Genre> genreList){
        return genreList.stream()
                .map(genre -> toDto(genre))
                .collect(Collectors.toList()
                );
    }
}
