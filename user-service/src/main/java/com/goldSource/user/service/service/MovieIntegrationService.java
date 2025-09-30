package com.goldSource.user.service.service;

import com.goldSource.user.service.client.MovieServiceClient;
import com.goldSource.user.service.dto.MovieDto;
import com.goldSource.user.service.dto.PageDto;
import com.goldSource.user.service.exceptions.MovieNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieIntegrationService {

    private static final Logger logger = LoggerFactory.getLogger(MovieIntegrationService.class);

    private final MovieServiceClient movieServiceClient;

    public MovieIntegrationService(MovieServiceClient movieServiceClient) {
        this.movieServiceClient = movieServiceClient;
    }

    public PageDto getAllMovies(int page, int size) {
        try {
            logger.info("Fetching all movies: page={}, size={}", page, size);
            PageDto result = movieServiceClient.getAllMovies(page, size);
            logger.info("Fetched {} movies from page {}", result.getContent().size(), page);
            return result;
        } catch (Exception e) {
            logger.error("Failed to fetch all movies: {}", e.getMessage());
            throw new MovieNotFoundException("No movies found.");
        }
    }

    public List<MovieDto> getMoviesByGenre(String genre) {
        try {
            logger.info("Fetching movies by genre: {}", genre);
            List<MovieDto> movies = movieServiceClient.getMoviesByGenre(genre);
            logger.info("Fetched {} movies for genre {}", movies.size(), genre);
            return movies;
        } catch (Exception e) {
            logger.error("Failed to fetch movies by genre {}: {}", genre, e.getMessage());
            throw new MovieNotFoundException("No movies found in genre " + genre);
        }
    }

    public List<MovieDto> getMoviesRatedByUser(Long userId) {
        try {
            logger.info("Fetching movies rated by user {}", userId);
            List<MovieDto> movies = movieServiceClient.getMoviesRatedByUser(userId);
            logger.info("Fetched {} movies rated by user {}", movies.size(), userId);
            return movies;
        } catch (Exception e) {
            logger.error("Failed to fetch movies rated by user {}: {}", userId, e.getMessage());
            throw new MovieNotFoundException("No movies found.");
        }
    }
}
