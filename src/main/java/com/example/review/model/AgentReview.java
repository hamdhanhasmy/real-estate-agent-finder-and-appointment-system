package com.example.review.model;

public class AgentReview implements Comparable<AgentReview> {
    private String reviewId;
    private String agentId;
    private int rating;
    private String headline;
    private String comment;

    // Default constructor
    public AgentReview() {}

    // Parameterized constructor
    public AgentReview(String reviewId, String agentId, int rating, String headline, String comment) {
        this.reviewId = reviewId;
        this.agentId = agentId;
        this.rating = rating;
        this.headline = headline;
        this.comment = comment;
    }

    // Getters and Setters
    public String getReviewId() {
        return reviewId;
    }

    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = rating;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "ReviewID: " + reviewId + "\n" +
                "AgentID: " + agentId + "\n" +
                "Rating: " + rating + "\n" +
                "Headline: " + headline + "\n" +
                "Comment: " + comment;
    }

    @Override
    public int compareTo(AgentReview other) {
        if (other == null || other.reviewId == null) {
            return 1;
        }
        if (this.reviewId == null) {
            return -1;
        }
        return this.reviewId.compareTo(other.reviewId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AgentReview other = (AgentReview) obj;
        return reviewId != null && reviewId.equals(other.reviewId);
    }

    @Override
    public int hashCode() {
        return reviewId != null ? reviewId.hashCode() : 0;
    }
}

