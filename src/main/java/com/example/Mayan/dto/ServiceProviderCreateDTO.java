package com.example.Mayan.dto;

import lombok.Data;

@Data
public class ServiceProviderCreateDTO {
    public String businessName;
    public String city;
    public String state;
    public Integer categoryId;

    public ServiceProviderCreateDTO() {
    }

    public ServiceProviderCreateDTO(String businessName, String city, String state, Integer categoryId) {
        this.businessName = businessName;
        this.city = city;
        this.state = state;
        this.categoryId = categoryId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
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

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
}
