package com.example.Mayan.entity;

import com.example.Mayan.enums.BookingStatusEnum;
import com.example.Mayan.enums.BookingTypeEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    private String bookingReference;
    private String customerName;
    private String customerEmail;
    private String customerPhone;

    @Enumerated(EnumType.STRING)
    private BookingTypeEnum bookingType;

    private Double baseAmount;
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private BookingStatusEnum bookingStatus;

    @ManyToOne
    private User user;

    @ManyToOne
    private Property property;
}

