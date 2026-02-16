package com.example.Mayan.dto;

import lombok.Data;

@Data
public class BookingCreateDTO {
    public Long userId;
    public Long propertyId;
    public String customerName;
    public String customerEmail;
    public String customerPhone;
    public Double baseAmount;

    public BookingCreateDTO() {
    }

    public BookingCreateDTO(Long userId, Long propertyId, String customerName, String customerEmail, String customerPhone, Double baseAmount) {
        this.userId = userId;
        this.propertyId = propertyId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.baseAmount = baseAmount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public Double getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(Double baseAmount) {
        this.baseAmount = baseAmount;
    }
}

