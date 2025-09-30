package com.goldSource.movie.service.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Entity
@Data
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String genre;
    @Min(value = 0, message = "Min avgRating must be at least 0")
    @Max(value = 5, message = "Max avgRating cannot exceed 10")
    private int avgRating=0;
    private int numberOfRatings;

    public Movie(String genre, String title) {
        this.genre = genre;
        this.title = title;
    }
}
