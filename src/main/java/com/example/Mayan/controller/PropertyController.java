package com.example.Mayan.controller;

import com.example.Mayan.dto.PropertyCreateDTO;
import com.example.Mayan.dto.PropertyResponseDTO;
import com.example.Mayan.entity.Property;
import com.example.Mayan.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    public PropertyResponseDTO create(@RequestBody PropertyCreateDTO dto) {
        return propertyService.create(dto);
    }

    @GetMapping
    public List<Property> getAll() {
        return propertyService.getAllProperties();
    }

    @GetMapping("/{id}")
    public Property getById(@PathVariable Long id) {
        return propertyService.getPropertyById(id);
    }


}

