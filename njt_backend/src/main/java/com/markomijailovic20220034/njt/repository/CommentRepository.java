package com.markomijailovic20220034.njt.repository;

import com.markomijailovic20220034.njt.entity.Comment;
import com.markomijailovic20220034.njt.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByMovieOrderByDateDesc(Movie movie);
}