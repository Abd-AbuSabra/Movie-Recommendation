package com.goldSource.movie.service.repository;

import com.goldSource.movie.service.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating,Long> {
    List<Rating> findAllRatingsByUserId(Long user_id);


}
