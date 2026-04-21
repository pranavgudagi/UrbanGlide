package com.urbanglide.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Rating Entity (from Class Diagram)
 * 
 * SOLID: Single Responsibility - Only handles rating data
 * GRASP: Information Expert - Rating knows its own score and comments
 */
@Entity
@Table(name = "rating")
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private Integer score;

    @Column(length = 500)
    private String comments;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "reviewer_id", nullable = false)
    private Account reviewer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "reviewee_id", nullable = false)
    private Account reviewee;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ride_id")
    private Ride ride;

    @Column
    private LocalDateTime createdAt = LocalDateTime.now();

    public Rating() {}

    public Rating(Integer score, String comments, Account reviewer, Account reviewee, Ride ride) {
        this.score = score;
        this.comments = comments;
        this.reviewer = reviewer;
        this.reviewee = reviewee;
        this.ride = ride;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    public Account getReviewer() { return reviewer; }
    public void setReviewer(Account reviewer) { this.reviewer = reviewer; }
    public Account getReviewee() { return reviewee; }
    public void setReviewee(Account reviewee) { this.reviewee = reviewee; }
    public Ride getRide() { return ride; }
    public void setRide(Ride ride) { this.ride = ride; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
