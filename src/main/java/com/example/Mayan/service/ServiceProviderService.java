package com.example.Mayan.service;

import com.example.Mayan.dto.ServiceProviderCreateDTO;
import com.example.Mayan.entity.ServiceCategory;
import com.example.Mayan.entity.ServiceProvider;
import com.example.Mayan.repository.ServiceCategoryRepository;
import com.example.Mayan.repository.ServiceProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceProviderService {

    private final ServiceProviderRepository providerRepo;
    private final ServiceCategoryRepository categoryRepo;

    public ServiceProvider create(ServiceProviderCreateDTO dto) {
        ServiceCategory category = categoryRepo.findById(dto.categoryId)
                .orElseThrow(() -> new RuntimeException("Invalid Category"));

        ServiceProvider provider = ServiceProvider.builder()
                .businessName(dto.businessName)
                .city(dto.city)
                .state(dto.state)
                .category(category)
                .isActive(true)
                .build();

        return providerRepo.save(provider);
    }

    public List<ServiceProvider> getAll() {
        return providerRepo.findAll();
    }

    public ServiceProvider getById(Long id) {
        return providerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
    }

    public void delete(Long id) {
        providerRepo.deleteById(id);
    }
}

