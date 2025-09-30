package com.goldSource.movie.service.controller;

import com.goldSource.movie.service.model.Movie;
import com.goldSource.movie.service.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @Operation(
            summary = "Get all movies (paginated)",
            description = "Retrieve a paginated list of all movies in the database."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movies retrieved successfully")
    })
    @GetMapping
    public Page<Movie> getAllMovies(
            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Number of movies per page", example = "5")
            @RequestParam(defaultValue = "5") int size
    ) {
        return movieService.getAllMovies(page, size);
    }

    @Operation(
            summary = "Get movies by genre",
            description = "Retrieve all movies that belong to a specific genre."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movies retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No movies found for this genre")
    })
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Movie>> getMoviesByGenre(
            @Parameter(description = "Movie genre (e.g. Action, Comedy)", example = "Action")
            @PathVariable String genre
    ) {
        List<Movie> movies = movieService.getMoviesByGenre(genre);
        return ResponseEntity.ok(movies);
    }

    @Operation(
            summary = "Create a new movie",
            description = "Add a new movie to the database."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Movie created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public ResponseEntity<Movie> createNewMovie(
            @Valid @RequestBody Movie movie
    ) {
        movieService.CreateNewMovie(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(movie);
    }
}
