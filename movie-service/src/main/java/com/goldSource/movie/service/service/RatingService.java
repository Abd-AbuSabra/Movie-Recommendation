package com.goldSource.movie.service.service;

import com.goldSource.movie.service.exceptions.MovieNotFoundException;
import com.goldSource.movie.service.model.Movie;
import com.goldSource.movie.service.model.Rating;
import com.goldSource.movie.service.repository.MovieRepository;
import com.goldSource.movie.service.repository.RatingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class RatingService {
    private static final Logger logger = LoggerFactory.getLogger(RatingService.class);

    RatingRepository ratingRepository;
    MovieRepository movieRepository;
    MovieService movieService;

    public RatingService(RatingRepository ratingRepository, MovieService movieService, MovieRepository movieRepository) {
        this.ratingRepository = ratingRepository;
        this.movieService = movieService;
        this.movieRepository = movieRepository;
    }

    public Rating CreateNewRating(Rating rating) {
        try {
            logger.info("Creating new rating for movieId={} by userId={}", rating.getMovieId(), rating.getUserId());

            Optional<Movie> optMovie = movieRepository.findById(rating.getMovieId());
            if (optMovie.isEmpty()) {
                logger.warn("Movie not found with id {}", rating.getMovieId());
                throw new MovieNotFoundException("No movie found with id " + rating.getMovieId());
            }

            Movie movie = optMovie.get();
            movie.setNumberOfRatings(movie.getNumberOfRatings() + 1);
            movieRepository.save(movie);
            logger.info("Updated numberOfRatings for movieId={} to {}", movie.getId(), movie.getNumberOfRatings());

            movieService.calculateAvgRating(movie.getId(), rating.getRating());
            logger.info("Calculated new average rating for movieId={}", movie.getId());

            Rating savedRating = ratingRepository.save(rating);
            logger.info("Saved new rating with id={}", savedRating.getId());

            return savedRating;

        } catch (DataAccessException dae) {
            logger.error("Database error while creating rating: {}", dae.getMessage());
            throw new RuntimeException("Failed to store rating due to DB error", dae);
        }
    }

    public List<Movie> getMoviesByUserId(Long userId) {
        logger.info("Fetching movies rated by userId={}", userId);

        List<Rating> ratings = ratingRepository.findAllRatingsByUserId(userId);
        if (ratings.isEmpty()) {
            logger.info("No ratings found for userId={}", userId);
            return Collections.emptyList();
        }

        List<Long> movieIds = ratings.stream()
                .map(Rating::getMovieId)
                .toList();

        List<Movie> movies = movieRepository.findAllById(movieIds);
        logger.info("Fetched {} movies for userId={}", movies.size(), userId);

        return movies;
    }
}
