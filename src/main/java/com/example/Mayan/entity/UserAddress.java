package com.example.Mayan.entity;

import com.example.Mayan.enums.AddressTypeEnum;
import jakarta.persistence.*;

@Entity
@Table(name="user_addresses")
public class UserAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private AddressTypeEnum addressType;

    private String city;
    private String state;
    private String pincode;

    public UserAddress() {
    }

    public UserAddress(Long addressId, User user, AddressTypeEnum addressType, String city, String state, String pincode) {
        this.addressId = addressId;
        this.user = user;
        this.addressType = addressType;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public AddressTypeEnum getAddressType() {
        return addressType;
    }

    public void setAddressType(AddressTypeEnum addressType) {
        this.addressType = addressType;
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

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}
