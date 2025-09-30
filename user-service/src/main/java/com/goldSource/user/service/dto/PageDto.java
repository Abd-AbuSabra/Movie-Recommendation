package com.goldSource.user.service.dto;

import lombok.Data;

import java.util.List;
@Data
public class PageDto {
    private List<MovieDto> content;
    private boolean last;
    private int number;
    private int size;
    private long totalElements;
    private int totalPages;
}
