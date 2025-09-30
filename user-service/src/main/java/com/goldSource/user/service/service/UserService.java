package com.goldSource.user.service.service;

import com.goldSource.user.service.dto.MovieDto;
import com.goldSource.user.service.dto.PageDto;
import com.goldSource.user.service.exceptions.MovieNotFoundException;
import com.goldSource.user.service.exceptions.UserNotFoundException;
import com.goldSource.user.service.model.User;
import com.goldSource.user.service.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    UserRepository userRepository;
    MovieIntegrationService movieIntegrationService;

    public UserService(UserRepository userRepository, MovieIntegrationService movieIntegrationService) {
        this.userRepository = userRepository;
        this.movieIntegrationService = movieIntegrationService;
    }

    public void CreateNewUser(User user) {
        try {
            logger.info("Creating new user: {}", user.getId());
            userRepository.save(user);
            logger.info("User created successfully: {}", user.getId());
        } catch (DataAccessException dae) {
            logger.error("Database error while creating user {}: {}", user.getId(), dae.getMessage());
            throw new RuntimeException("Failed to store user due to DB error", dae);
        }
    }

    public User getUserById(Long userId) {
        try {
            logger.info("Fetching user with id {}", userId);
            Optional<User> optUser = userRepository.findById(userId);
            if (optUser.isEmpty()) {
                logger.warn("No user found with id {}", userId);
                throw new UserNotFoundException("No user found with id " + userId);
            }
            logger.info("User found: {}", userId);
            return optUser.get();
        } catch (DataAccessException dae) {
            logger.error("Database error while fetching user {}: {}", userId, dae.getMessage());
            throw new RuntimeException("Failed to fetch user due to DB error", dae);
        }
    }

    public List<MovieDto> getRecommendedMovies(Long userId) {
        logger.info("Getting recommended movies for user {}", userId);
        List<MovieDto> ratedMovies = movieIntegrationService.getMoviesRatedByUser(userId);
        if (ratedMovies.isEmpty()) {
            logger.info("User {} has not rated any movies, fetching all movies", userId);
            return getAllMovies();  // checkEmpty called inside
        } else {
            logger.info("User {} has rated movies, fetching recommendations by genre", userId);
            return getRecommendationsByGenre(ratedMovies);  // checkEmpty called inside
        }
    }

    private List<MovieDto> getAllMovies() {
        logger.info("Fetching all movies page by page");
        List<MovieDto> allMovies = new ArrayList<>();
        int page = 0;
        int size = 5;
        boolean isLast = false;

        while (!isLast) {
            PageDto response = movieIntegrationService.getAllMovies(page, size);
            if (response.getContent() != null && !response.getContent().isEmpty()) {
                allMovies.addAll(response.getContent());
            }
            isLast = response.isLast();
            page++;
        }

        checkEmpty(allMovies, "No movies found."); // <-- throws if empty
        logger.info("Total movies fetched: {}", allMovies.size());
        return allMovies;
    }

    private List<MovieDto> getRecommendationsByGenre(List<MovieDto> ratedMovies) {
        logger.info("Getting recommended movies based on rated movies ({} rated)", ratedMovies.size());
        Set<MovieDto> recommendedMovies = new HashSet<>();

        for (MovieDto ratedMovie : ratedMovies) {
            List<MovieDto> moviesByGenre = movieIntegrationService.getMoviesByGenre(ratedMovie.getGenre());
            if (moviesByGenre != null && !moviesByGenre.isEmpty()) {
                recommendedMovies.addAll(moviesByGenre);
            }
        }

        // Remove already rated or seen movies
        recommendedMovies.removeAll(ratedMovies);

        if (recommendedMovies.isEmpty()) {
            logger.info("No genre-based recommendations found, fetching all movies");
            List<MovieDto> unRecommendedMovies = getAllMovies();
            unRecommendedMovies.removeAll(ratedMovies);
            return unRecommendedMovies;
        }

        logger.info("Total recommended movies: {}", recommendedMovies.size());
        return new ArrayList<>(recommendedMovies);
    }

    private void checkEmpty(Collection<?> collection, String message) {
        if (collection == null || collection.isEmpty()) {
            logger.warn(message);
            throw new MovieNotFoundException(message);
        }
    }
}
