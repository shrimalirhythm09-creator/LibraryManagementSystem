package com.LibraryManagementSystem.repositary;

import com.LibraryManagementSystem.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GenreRepositary extends JpaRepository<Genre,Long> {

    List<Genre> findByActiveTrueOrderByDisplayOrderAsc();

    List<Genre> findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();

    List<Genre> findByParentGenreIdAndActiveTrueOrderByDisplayOrderAsc(
            Long parentGenreId
    );

    long countByActiveTrue();
//
//    @Query("select count(b) from book b where b.genre.id=:genreId")
//    Long CountBooksByGenre(@Param("genreId") Long genreId);

}
