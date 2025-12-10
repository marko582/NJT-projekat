package com.markomijailovic20220034.njt.repository;

import com.markomijailovic20220034.njt.entity.Movie;
import com.markomijailovic20220034.njt.entity.Rating;
import com.markomijailovic20220034.njt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByMovie(Movie movie);
    Rating findByUserAndMovie(User user, Movie movie);
}