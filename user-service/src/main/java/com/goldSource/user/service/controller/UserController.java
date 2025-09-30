package com.goldSource.user.service.controller;

import com.goldSource.user.service.dto.MovieDto;
import com.goldSource.user.service.dto.PageDto;
import com.goldSource.user.service.model.User;
import com.goldSource.user.service.service.MovieIntegrationService;
import com.goldSource.user.service.service.UserService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "User Controller", description = "Endpoints for managing users and movies related to users")
public class UserController {

    private final UserService userService;
    private final MovieIntegrationService movieIntegrationService;

    public UserController(UserService userService, MovieIntegrationService movieIntegrationService) {
        this.userService = userService;
        this.movieIntegrationService = movieIntegrationService;
    }

    @PostMapping
    @Operation(summary = "Create a new user", description = "Creates a new user in the system")
    public ResponseEntity<User> createNewUser(@Valid @RequestBody User user){
        userService.CreateNewUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Get user by ID", description = "Retrieves a user by their ID")
    public ResponseEntity<User> getMoviesRatedByUser(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}/movies")
    @Operation(summary = "Get movies rated by user", description = "Returns all movies rated by a specific user")
    public ResponseEntity<List<MovieDto>> getUserMovies(@PathVariable Long userId) {
        List<MovieDto> movies = movieIntegrationService.getMoviesRatedByUser(userId);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/movies")
    @Operation(summary = "Get all movies", description = "Returns a paginated list of all movies")
    public ResponseEntity<PageDto> getAllMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        PageDto movies = movieIntegrationService.getAllMovies(page, size);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/movies/genre/{genre}")
    @Operation(summary = "Get movies by genre", description = "Returns all movies of a given genre")
    public ResponseEntity<List<MovieDto>> getMoviesByGenre(@PathVariable String genre) {
        List<MovieDto> movies = movieIntegrationService.getMoviesByGenre(genre);
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{userId}/recommended-movies")
    @Operation(summary = "Get recommended movies for user", description = "Returns recommended movies for a user based on their ratings")
    public ResponseEntity<List<MovieDto>> getRecommendedMovies(@PathVariable Long userId) {
        List<MovieDto> recommendedMovies = userService.getRecommendedMovies(userId);
        return ResponseEntity.ok(recommendedMovies);
    }
}
