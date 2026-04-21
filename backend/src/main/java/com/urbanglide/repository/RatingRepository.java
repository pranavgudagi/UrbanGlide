package com.urbanglide.repository;

import com.urbanglide.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, String> {
    List<Rating> findByRevieweeId(String revieweeId);
    List<Rating> findByReviewerId(String reviewerId);
    List<Rating> findByRideRideId(String rideId);
}
