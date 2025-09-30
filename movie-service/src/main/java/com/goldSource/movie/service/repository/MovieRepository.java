package com.goldSource.movie.service.repository;

import com.goldSource.movie.service.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {
    List<Movie> findAllMoviesByGenre(String genre);

}
