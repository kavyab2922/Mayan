package com.example.Mayan.entity;

import com.example.Mayan.enums.RevenueEntityTypeEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "revenue_tracking")
public class RevenueTracking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long revenueId;

    @Enumerated(EnumType.STRING)
    private RevenueEntityTypeEnum entityType;

    private Long entityId;

    private LocalDate revenueDate;

    private Integer totalBookings;
    private Integer completedBookings;
    private Integer cancelledBookings;

    private Double totalRevenue;
    private Double platformCommission;
    private Double netRevenue;
    private Double totalRefunds;
}
