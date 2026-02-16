package com.example.Mayan.controller;

import com.example.Mayan.dto.RevenueCreateDTO;
import com.example.Mayan.entity.RevenueTracking;
import com.example.Mayan.service.RevenueTrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/revenue")
@RequiredArgsConstructor
public class RevenueTrackingController {

    private final RevenueTrackingService service;

    @PostMapping
    public RevenueTracking create(@RequestBody RevenueCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<RevenueTracking> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public RevenueTracking getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
