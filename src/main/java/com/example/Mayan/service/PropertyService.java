package com.example.Mayan.service;

import com.example.Mayan.dto.PropertyCreateDTO;
import com.example.Mayan.dto.PropertyResponseDTO;
import com.example.Mayan.entity.Property;
import com.example.Mayan.entity.PropertyType;
import com.example.Mayan.repository.PropertyRepository;
import com.example.Mayan.repository.PropertyTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyTypeRepository typeRepository;

    public PropertyResponseDTO create(PropertyCreateDTO dto) {

        PropertyType type = typeRepository.findById(dto.propertyTypeId).orElseThrow();

        Property property = Property.builder()
                .propertyName(dto.propertyName)
                .city(dto.city)
                .state(dto.state)
                .propertyType(type)
                .isActive(true)
                .build();

        Property saved = propertyRepository.save(property);

        PropertyResponseDTO res = new PropertyResponseDTO();
        res.propertyId = saved.getPropertyId();
        res.propertyName = saved.getPropertyName();
        res.city = saved.getCity();

        return res;



    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));
    }

}

