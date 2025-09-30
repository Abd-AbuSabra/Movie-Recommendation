package com.goldSource.movie.service.controller;

import com.goldSource.movie.service.model.Movie;
import com.goldSource.movie.service.model.Rating;
import com.goldSource.movie.service.service.RatingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @Operation(
            summary = "Create a new rating",
            description = "Submit a rating for a movie by a specific user."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Rating created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public ResponseEntity<Rating> createNewMovie(
            @Valid @RequestBody Rating rating
    ) {
        ratingService.CreateNewRating(rating);
        return ResponseEntity.status(HttpStatus.CREATED).body(rating);
    }

    @Operation(
            summary = "Get movies rated by a user",
            description = "Retrieve all movies that a specific user has rated."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movies retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No ratings found for the specified user")
    })
    @GetMapping("/{userId}")
    public ResponseEntity<List<Movie>> getMoviesRatedByUser(
            @Parameter(description = "User ID", example = "1")
            @PathVariable Long userId
    ) {
        List<Movie> movies = ratingService.getMoviesByUserId(userId);
        return ResponseEntity.ok(movies);
    }
}
