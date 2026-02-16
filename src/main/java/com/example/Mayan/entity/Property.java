package com.example.Mayan.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long propertyId;

    private String propertyName;
    private String slug;
    private String city;
    private String state;

    @ManyToOne
    private PropertyType propertyType;

    @ManyToOne
    private User owner;

    private Boolean isActive;
}
