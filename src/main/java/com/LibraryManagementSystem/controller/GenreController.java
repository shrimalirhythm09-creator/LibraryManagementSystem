package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.dto.GenreDto;
import com.LibraryManagementSystem.exception.GenreException;
import com.LibraryManagementSystem.model.Genre;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @PostMapping("/create")
    public ResponseEntity<GenreDto> addGenre(@RequestBody GenreDto genre){
        GenreDto  createdGenre =  genreService.createdGenre(genre);
       return ResponseEntity.ok(createdGenre);
    }

    @GetMapping()
    public ResponseEntity<?> getALlGenres(){
        List<GenreDto> genres =  genreService.getAllGenres();
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/{genreId}")
    public ResponseEntity<?> getGenreById(
            @PathVariable("genreId") Long genreId) throws GenreException {
        GenreDto genreDto = genreService.getGenreById(genreId);
        return ResponseEntity.ok(genreDto);
    }


    @PutMapping("/{genreId}")
    public ResponseEntity<?> updateGenre(
            @PathVariable("genreId") Long genreId,
            @RequestBody GenreDto genreDto) throws GenreException {
        GenreDto genre = genreService.updateGenre(genreId,genreDto);
        return ResponseEntity.ok(genreDto);
    }

    @DeleteMapping("/{genreId}")
    public ResponseEntity<?> deleteGenre(
            @PathVariable("genreId") Long genreId)
            throws GenreException {
        GenreDto genre = genreService.deleteGenre(genreId);
        ApiResponse response = new ApiResponse("Genre Deleted - soft delete",true);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{genreId}/hard")
    public ResponseEntity<?> hardDeleteGenre(
            @PathVariable("genreId") Long genreId)
            throws GenreException {
        GenreDto genre = genreService.hardDeleteGenre(genreId);
        ApiResponse response = new ApiResponse("Genre Deleted - hard delete",true);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/top-level")
    public ResponseEntity<?> getTopLevelGenre(){
        List<GenreDto> genreDto = genreService.getTopLevelGenres();
        return ResponseEntity.ok(genreDto);
    }


    @GetMapping("/count")
    public ResponseEntity<?> getTotalActiveGenres()  {
        Long genres = genreService.getTotalActiveGenres();
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/{id}/book-count")
    public ResponseEntity<?> getBookCountByGenres(
            @PathVariable Long id
    ){
        Long count = genreService.getBookCountByGenre(id);
        return ResponseEntity.ok(count);
    }


}
