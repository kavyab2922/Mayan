package com.example.Mayan.entity;

import com.example.Mayan.enums.ReviewMediaTypeEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewMedia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mediaId;

    private String mediaUrl;

    @Enumerated(EnumType.STRING)
    private ReviewMediaTypeEnum mediaType;

    @ManyToOne
    private Review review;
}

