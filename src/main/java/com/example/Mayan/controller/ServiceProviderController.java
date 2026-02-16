package com.example.Mayan.controller;

import com.example.Mayan.dto.ServiceProviderCreateDTO;
import com.example.Mayan.entity.ServiceProvider;
import com.example.Mayan.service.ServiceProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class ServiceProviderController {

    private final ServiceProviderService providerService;

    @PostMapping
    public ServiceProvider create(@RequestBody ServiceProviderCreateDTO dto) {
        return providerService.create(dto);
    }

    @GetMapping
    public List<ServiceProvider> getAll() {
        return providerService.getAll();
    }

    @GetMapping("/{id}")
    public ServiceProvider getById(@PathVariable Long id) {
        return providerService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        providerService.delete(id);
    }
}

