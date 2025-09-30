package com.goldSource.user.service.client;


import com.goldSource.user.service.dto.MovieDto;
import com.goldSource.user.service.dto.PageDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "movie-service-client",
        url = "${app.movie-service.url}"
)
public interface MovieServiceClient {

    // Movie Controller endpoints
    @GetMapping("/movies")
    PageDto getAllMovies(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size
    );


    @GetMapping("/movies/genre/{genre}")
    List<MovieDto> getMoviesByGenre(@PathVariable("genre") String genre);

    // Rating Controller endpoint
    @GetMapping("/ratings/{userId}")
    List<MovieDto> getMoviesRatedByUser(@PathVariable("userId") Long userId);
}