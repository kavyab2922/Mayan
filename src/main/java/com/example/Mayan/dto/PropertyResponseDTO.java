package com.example.Mayan.dto;

import lombok.Data;

@Data
public class PropertyResponseDTO {
    public Long propertyId;
    public String propertyName;
    public String city;

    public PropertyResponseDTO() {
    }

    public PropertyResponseDTO(Long propertyId, String propertyName, String city) {
        this.propertyId = propertyId;
        this.propertyName = propertyName;
        this.city = city;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
