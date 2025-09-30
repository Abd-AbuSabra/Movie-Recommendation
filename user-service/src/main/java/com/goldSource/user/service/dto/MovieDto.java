package com.goldSource.user.service.dto;

import lombok.Data;

@Data
public class MovieDto {
    private Long id;
    private String title;
    private String genre;
    private int avgRating;
    private int numberOfRatings;
}