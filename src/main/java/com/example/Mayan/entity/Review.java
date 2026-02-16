package com.example.Mayan.entity;

import com.example.Mayan.enums.ReviewEntityTypeEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    private Double overallRating;
    private String title;
    private String reviewText;

    @Enumerated(EnumType.STRING)
    private ReviewEntityTypeEnum entityType;

    private Long entityId;

    @ManyToOne
    private Booking booking;

    @ManyToOne
    private User user;
}

