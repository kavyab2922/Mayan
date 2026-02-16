package com.example.Mayan.dto;

public class UserRegisterDTO {
    public String email;
    public String phone;
    public String password;
    public String firstName;

    public UserRegisterDTO() {
    }

    public UserRegisterDTO(String email, String phone, String password, String firstName) {
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}
