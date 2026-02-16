package com.example.Mayan.dto;

public class UserResponseDTO {
    public Long userId;
    public String email;
    public Boolean verified;

    public UserResponseDTO() {
    }

    public UserResponseDTO(Long userId, String email, Boolean verified) {
        this.userId = userId;
        this.email = email;
        this.verified = verified;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getVerified() {
        return verified;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }
}
