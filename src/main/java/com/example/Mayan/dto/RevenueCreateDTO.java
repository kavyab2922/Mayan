package com.example.Mayan.dto;

import lombok.Data;

@Data
public class RevenueCreateDTO {
    public String entityType;
    public Long entityId;
    public String revenueDate;
    public Double totalRevenue;

    public RevenueCreateDTO() {
    }

    public RevenueCreateDTO(String entityType, Long entityId, String revenueDate, Double totalRevenue) {
        this.entityType = entityType;
        this.entityId = entityId;
        this.revenueDate = revenueDate;
        this.totalRevenue = totalRevenue;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getRevenueDate() {
        return revenueDate;
    }

    public void setRevenueDate(String revenueDate) {
        this.revenueDate = revenueDate;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}
