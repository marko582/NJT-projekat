package com.markomijailovic20220034.njt.service;

import com.markomijailovic20220034.njt.dto.CommentDTO;
import com.markomijailovic20220034.njt.dto.RatingDTO;
import com.markomijailovic20220034.njt.entity.Comment;
import com.markomijailovic20220034.njt.entity.Movie;
import com.markomijailovic20220034.njt.entity.Rating;
import com.markomijailovic20220034.njt.entity.User;
import com.markomijailovic20220034.njt.repository.CommentRepository;
import com.markomijailovic20220034.njt.repository.MovieRepository;
import com.markomijailovic20220034.njt.repository.RatingRepository;
import com.markomijailovic20220034.njt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    private final RatingRepository ratingRepository;
    private final CommentRepository commentRepository;

    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    public Optional<Movie> findById(Long id) {
        return movieRepository.findById(id);
    }

    public List<Movie> searchByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    public Rating rateMovie(String username, Long movieId, int value) {
        if (value < 1 || value > 5) throw new RuntimeException("Rating must be between 1 and 5");
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Movie movie = findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Rating rating = ratingRepository.findByUserAndMovie(user, movie);
        if (rating == null) {
            rating = Rating.builder().user(user).movie(movie).value(value).build();
        } else {
            rating.setValue(value);
        }
        return ratingRepository.save(rating);
    }

    public Comment addComment(String username, Long movieId, String text) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Movie movie = findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        Comment comment = Comment.builder()
                .user(user)
                .movie(movie)
                .text(text)
                .date(LocalDateTime.now())
                .build();
        return commentRepository.save(comment);
    }

    public List<RatingDTO> getRatingsForMovie(Long movieId) {
        Movie movie = findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return ratingRepository.findByMovie(movie).stream()
                .map(r -> new RatingDTO(r.getId(), r.getUser().getUsername(), r.getValue()))
                .collect(Collectors.toList());
    }

    public List<CommentDTO> getCommentsForMovie(Long movieId) {
        Movie movie = findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return commentRepository.findByMovieOrderByDateDesc(movie).stream()
                .map(c -> new CommentDTO(c.getId(), c.getUser().getUsername(), c.getText()))
                .collect(Collectors.toList());
    }
}
