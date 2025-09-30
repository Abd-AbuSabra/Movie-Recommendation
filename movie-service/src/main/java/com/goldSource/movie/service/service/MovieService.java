package com.goldSource.movie.service.service;

import com.goldSource.movie.service.exceptions.MovieNotFoundException;
import com.goldSource.movie.service.model.Movie;
import com.goldSource.movie.service.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private static final Logger logger = LoggerFactory.getLogger(MovieService.class);

    MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Page<Movie> getAllMovies(int page, int size) {
        try {
            logger.info("Fetching all movies: page={}, size={}", page, size);

            Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
            Page<Movie> movies = movieRepository.findAll(pageable);

            if (movies.isEmpty()) {
                logger.warn("No movies found on page={} with size={}", page, size);
                throw new MovieNotFoundException("No movies found.");
            }

            logger.info("Fetched {} movies from page={}", movies.getNumberOfElements(), page);
            return movies;
        } catch (DataAccessException dae) {
            logger.error("Database error while fetching all movies: {}", dae.getMessage());
            throw new RuntimeException("Failed to retrieve movies due to DB error", dae);
        }
    }

    public List<Movie> getMoviesByGenre(String genre) {
        try {
            logger.info("Fetching movies by genre={}", genre);
            List<Movie> movies = movieRepository.findAllMoviesByGenre(genre);

            if (movies.isEmpty()) {
                logger.warn("No movies found in genre {}", genre);
                throw new MovieNotFoundException("No movies found in genre " + genre);
            }

            logger.info("Fetched {} movies for genre={}", movies.size(), genre);
            return movies;
        } catch (DataAccessException dae) {
            logger.error("Database error while fetching movies by genre {}: {}", genre, dae.getMessage());
            throw new RuntimeException("Failed to retrieve movies due to DB error", dae);
        }
    }

    public void CreateNewMovie(Movie movie) {
        try {
            logger.info("Creating new movie: title={}", movie.getTitle());
            movieRepository.save(movie);
            logger.info("Saved new movie with id={}", movie.getId());
        } catch (DataAccessException dae) {
            logger.error("Database error while creating movie {}: {}", movie.getTitle(), dae.getMessage());
            throw new RuntimeException("Failed to store movie due to DB error", dae);
        }
    }

    public void calculateAvgRating(Long movieId, int rating) {
        logger.info("Calculating new average rating for movieId={} with new rating={}", movieId, rating);

        Optional<Movie> optMovie = movieRepository.findById(movieId);
        if (optMovie.isEmpty()) {
            logger.warn("Movie not found with id {}", movieId);
            throw new MovieNotFoundException("No movie found with id " + movieId);
        }

        Movie movie = optMovie.get();
        int oldRating = movie.getAvgRating();
        int numOfRating = movie.getNumberOfRatings();

        movie.setAvgRating((oldRating + rating) / numOfRating);
        movieRepository.save(movie);

        logger.info("Updated average rating for movieId={} to {}", movieId, movie.getAvgRating());
    }
}
