package com.markomijailovic20220034.njt.controller;

import com.markomijailovic20220034.njt.dto.UserDTO;
import com.markomijailovic20220034.njt.entity.Movie;
import com.markomijailovic20220034.njt.entity.User;
import com.markomijailovic20220034.njt.repository.UserRepository;
import com.markomijailovic20220034.njt.config.WebSecurityConfig;
import com.markomijailovic20220034.njt.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final WebSecurityConfig securityConfig;
    private final UserRepository userRepository;

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody UserDTO request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        if (request.getNewPassword() != null && !request.getNewPassword().isEmpty()) {
            if (!securityConfig.passwordEncoder().matches(request.getOldPassword(), user.getPassword())) {
                throw new RuntimeException("Old password is not correct");
            }
            user.setPassword(securityConfig.passwordEncoder().encode(request.getNewPassword()));
        }

        userRepository.save(user);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/{userId}/favorites/{movieId}")
    public ResponseEntity<String> addToFavorites(@PathVariable Long userId, @PathVariable Long movieId) {
        userService.addToFavorites(userId, movieId);
        return ResponseEntity.ok("Movie added to favorites!");
    }

    @DeleteMapping("/{userId}/favorites/{movieId}")
    public ResponseEntity<String> removeFromFavorites(@PathVariable Long userId, @PathVariable Long movieId) {
        userService.removeFromFavorites(userId, movieId);
        return ResponseEntity.ok("Movie removed from favorites!");
    }

    @GetMapping("/{userId}/favorites")
    public Set<Movie> getFavorites(@PathVariable Long userId) {
        return userService.getFavorites(userId);
    }

    @PostMapping("/{userId}/watchlist/{movieId}")
    public ResponseEntity<String> addToWatchlist(@PathVariable Long userId, @PathVariable Long movieId) {
        userService.addToWatchlist(userId, movieId);
        return ResponseEntity.ok("Movie added to watchlist!");
    }

    @DeleteMapping("/{userId}/watchlist/{movieId}")
    public ResponseEntity<String> removeFromWatchlist(@PathVariable Long userId, @PathVariable Long movieId) {
        userService.removeFromWatchlist(userId, movieId);
        return ResponseEntity.ok("Movie removed from watchlist!");
    }

    @GetMapping("/{userId}/watchlist")
    public Set<Movie> getWatchlist(@PathVariable Long userId) {
        return userService.getWatchlist(userId);
    }

}

