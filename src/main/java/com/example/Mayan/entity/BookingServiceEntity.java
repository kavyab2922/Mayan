package com.example.Mayan.entity;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookingServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingServiceId;

    @ManyToOne
    private Booking booking;

    @ManyToOne
    private ServiceProvider provider;

    private Double basePrice;
    private Double totalPrice;
}
