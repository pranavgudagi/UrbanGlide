package com.urbanglide.service;

import com.urbanglide.model.Account;
import com.urbanglide.model.Rating;
import com.urbanglide.model.Ride;
import com.urbanglide.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.logging.Logger;

/**
 * RatingService - Handles rating operations
 * 
 * SOLID: Single Responsibility - Only handles rating logic
 * Structural: Composite Pattern - Aggregates multiple ratings into average score
 */
@Service
public class RatingService {

    private static final Logger log = Logger.getLogger(RatingService.class.getName());
    private final RatingRepository ratingRepository;

    @Autowired
    public RatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public Rating submitRating(Account reviewer, Account reviewee, Ride ride,
                                Integer score, String comments) {
        Rating rating = new Rating(score, comments, reviewer, reviewee, ride);
        Rating saved = ratingRepository.save(rating);

        List<Rating> allRatings = ratingRepository.findByRevieweeId(reviewee.getId());
        double avgRating = allRatings.stream()
                .mapToInt(Rating::getScore)
                .average()
                .orElse(0.0);
        reviewee.setRating(Math.round(avgRating * 10.0) / 10.0);

        log.info("Rating " + score + " submitted for " + reviewee.getName() + " by " + reviewer.getName());
        return saved;
    }

    public List<Rating> getRatingsForAccount(String accountId) {
        return ratingRepository.findByRevieweeId(accountId);
    }

    public List<Rating> getRatingsByAccount(String accountId) {
        return ratingRepository.findByReviewerId(accountId);
    }

    public List<Rating> getRatingsForRide(String rideId) {
        return ratingRepository.findByRideRideId(rideId);
    }
}
