package com.example.Mayan.dto;

import lombok.Data;

@Data
public class ReviewCreateDTO {
    public Long bookingId;
    public Long userId;
    public Double overallRating;
    public String title;
    public String reviewText;
    public Long entityId;
    public String entityType;

    public ReviewCreateDTO() {
    }

    public ReviewCreateDTO(Long bookingId, Long userId, Double overallRating, String title, String reviewText, Long entityId, String entityType) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.overallRating = overallRating;
        this.title = title;
        this.reviewText = reviewText;
        this.entityId = entityId;
        this.entityType = entityType;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getOverallRating() {
        return overallRating;
    }

    public void setOverallRating(Double overallRating) {
        this.overallRating = overallRating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }
}

