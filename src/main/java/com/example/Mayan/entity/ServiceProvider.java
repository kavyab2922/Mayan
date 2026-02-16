package com.example.Mayan.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long providerId;

    private String businessName;
    private String slug;
    private String city;
    private String state;

    @ManyToOne
    private User user;

    @ManyToOne
    private ServiceCategory category;

    private Boolean isActive;
}
