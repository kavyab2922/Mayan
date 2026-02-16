package com.example.Mayan.service;

import com.example.Mayan.dto.ReviewCreateDTO;
import com.example.Mayan.entity.Booking;
import com.example.Mayan.entity.Review;
import com.example.Mayan.entity.User;
import com.example.Mayan.enums.ReviewEntityTypeEnum;
import com.example.Mayan.repository.BookingRepository;
import com.example.Mayan.repository.ReviewRepository;
import com.example.Mayan.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepo;
    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;

    public Review create(ReviewCreateDTO dto) {

        Booking booking = bookingRepo.findById(dto.bookingId)
                .orElseThrow(() -> new RuntimeException("Invalid Booking"));

        User user = userRepo.findById(dto.userId)
                .orElseThrow(() -> new RuntimeException("Invalid User"));

        Review review = Review.builder()
                .overallRating(dto.overallRating)
                .title(dto.title)
                .reviewText(dto.reviewText)
                .entityId(dto.entityId)
                .entityType(ReviewEntityTypeEnum.valueOf(dto.entityType))
                .booking(booking)
                .user(user)
                .build();

        return reviewRepo.save(review);
    }

    public List<Review> getAll() {
        return reviewRepo.findAll();
    }

    public Review getById(Long id) {
        return reviewRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }

    public void delete(Long id) {
        reviewRepo.deleteById(id);
    }
}

