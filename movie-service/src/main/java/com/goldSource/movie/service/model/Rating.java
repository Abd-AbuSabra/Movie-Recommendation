package com.goldSource.movie.service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Entity
@Data
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    private Long userId;
    @NotNull
    private Long movieId;
    @NotNull
    @Min(value = 1, message = "Min rating must be at least 1")
    @Max(value = 5, message = "Max rating cannot exceed 5")
    private int rating;

    public Rating(int rating, Long movie_id, Long user_id) {
        this.rating = rating;
        this.movieId = movie_id;
        this.userId = user_id;
    }
}
