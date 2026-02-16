package com.example.Mayan.service;

import com.example.Mayan.dto.RevenueCreateDTO;
import com.example.Mayan.entity.RevenueTracking;
import com.example.Mayan.enums.RevenueEntityTypeEnum;
import com.example.Mayan.repository.RevenueTrackingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RevenueTrackingService {

    private final RevenueTrackingRepository repo;

    public RevenueTracking create(RevenueCreateDTO dto) {

        RevenueTracking revenue = RevenueTracking.builder()
                .entityType(RevenueEntityTypeEnum.valueOf(dto.entityType))
                .entityId(dto.entityId)
                .revenueDate(LocalDate.parse(dto.revenueDate))
                .totalRevenue(dto.totalRevenue)
                .totalBookings(0)
                .completedBookings(0)
                .cancelledBookings(0)
                .platformCommission(0.0)
                .netRevenue(dto.totalRevenue)
                .totalRefunds(0.0)
                .build();

        return repo.save(revenue);
    }

    public List<RevenueTracking> getAll() {
        return repo.findAll();
    }

    public RevenueTracking getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Revenue not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
