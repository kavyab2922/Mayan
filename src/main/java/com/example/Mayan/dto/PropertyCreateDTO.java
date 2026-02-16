package com.example.Mayan.dto;

import lombok.Data;

@Data
public class PropertyCreateDTO {
    public String propertyName;
    public String city;
    public String state;
    public Integer propertyTypeId;

    public PropertyCreateDTO() {
    }

    public PropertyCreateDTO(String propertyName, String city, String state, Integer propertyTypeId) {
        this.propertyName = propertyName;
        this.city = city;
        this.state = state;
        this.propertyTypeId = propertyTypeId;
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

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Integer getPropertyTypeId() {
        return propertyTypeId;
    }

    public void setPropertyTypeId(Integer propertyTypeId) {
        this.propertyTypeId = propertyTypeId;
    }
}

