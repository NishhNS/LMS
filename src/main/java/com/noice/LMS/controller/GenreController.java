package com.noice.LMS.controller;

import com.noice.LMS.exception.GenreException;
import com.noice.LMS.modal.Genre;
import com.noice.LMS.payload.dto.GenreDTO;
import com.noice.LMS.payload.response.ApiResponse;
import com.noice.LMS.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    @PostMapping("/create")
    public ResponseEntity<GenreDTO> addGenre(@RequestBody GenreDTO genre) {
        GenreDTO createdGenre = genreService.createGenre(genre);
        return ResponseEntity.ok(createdGenre);
        //return null;
    }

    @GetMapping()
    public ResponseEntity<?> getAllGenre() {
        List<GenreDTO> genres = genreService.getAllGenres();
        return ResponseEntity.ok(genres);
        //return null;
    }

    @GetMapping("/{genreId}")
    public ResponseEntity<?> getGenreById(@RequestParam("genreId") Long genreId) throws GenreException {
        GenreDTO genres = genreService.getGenreById(genreId);
        return ResponseEntity.ok(genres);
    }

    @PutMapping("/{genreId}")
    public ResponseEntity<?> updateGenre(@RequestParam("genreId") Long genreId, @RequestBody GenreDTO genre) throws GenreException {
        GenreDTO genres = genreService.updateGenre(genreId, genre);
        return ResponseEntity.ok(genres);
    }

    @DeleteMapping("/{genreId}")
    public ResponseEntity<?> deleteGenre(@RequestParam("genreId") Long genreId) throws GenreException {
        genreService.deleteGenre(genreId);
        return ResponseEntity.ok(new ApiResponse("Genre Soft-Deleted", true));
    }

    @DeleteMapping("/{genreId}/hard")
    public ResponseEntity<?> hardDeleteGenre(@RequestParam("genreId") Long genreId) throws GenreException {
        genreService.hardDeleteGenre(genreId);
        return ResponseEntity.ok(new ApiResponse("Genre Hard-Deleted", true));
    }

    @GetMapping("/topLevelGenres")
    public ResponseEntity<?> getTopLevelGenre() {
        List<GenreDTO> genres = genreService.getTopLevelGenres();
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/count")
    public ResponseEntity<?> getTotalActiveGenres() {
     Long genres = genreService.getTotalActiveGenres();
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/{id}/bookCount")
    public ResponseEntity<?> getBookCountByGenre(@PathVariable Long id) {
        Long genres = genreService.getBookCountByGenre(id);
        return ResponseEntity.ok(genres);
    }

}
