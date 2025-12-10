package com.markomijailovic20220034.njt.controller;

import com.markomijailovic20220034.njt.dto.CommentDTO;
import com.markomijailovic20220034.njt.dto.RatingDTO;
import com.markomijailovic20220034.njt.entity.Comment;
import com.markomijailovic20220034.njt.entity.Movie;
import com.markomijailovic20220034.njt.entity.Rating;
import com.markomijailovic20220034.njt.repository.MovieRepository;
import com.markomijailovic20220034.njt.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;
    private final MovieRepository movieRepository;

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        return movieService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Movie> searchMovies(@RequestParam String title) {
        return movieService.searchByTitle(title);
    }

    @PostMapping("/{id}/rate")
    public Rating rateMovie(@RequestParam String username, @PathVariable Long id, @RequestParam int value) {
        return movieService.rateMovie(username, id, value);
    }

    @PostMapping("/{id}/comment")
    public Comment addComment(@RequestParam String username, @PathVariable Long id, @RequestParam String text) {
        return movieService.addComment(username, id, text);
    }

    @GetMapping("/{id}/ratings")
    public List<RatingDTO> getRatings(@PathVariable Long id) {
        return movieService.getRatingsForMovie(id);
    }

    @GetMapping("/{id}/comments")
    public List<CommentDTO> getComments(@PathVariable Long id) {
        return movieService.getCommentsForMovie(id);
    }


}
