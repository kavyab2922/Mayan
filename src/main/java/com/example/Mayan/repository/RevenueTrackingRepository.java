package com.example.Mayan.repository;

import com.example.Mayan.entity.RevenueTracking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RevenueTrackingRepository
        extends JpaRepository<RevenueTracking, Long> {
}
