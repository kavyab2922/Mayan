package com.example.Mayan.entity;

import com.example.Mayan.enums.AmenityCategoryEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer amenityId;

    private String amenityName;

    @Enumerated(EnumType.STRING)
    private AmenityCategoryEnum category;
}
