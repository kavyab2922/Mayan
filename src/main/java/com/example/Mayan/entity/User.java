package com.example.Mayan.entity;

import com.example.Mayan.enums.GenderEnum;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Builder

@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String phone;

    private String passwordHash;
    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private GenderEnum gender;

    private Boolean isActive = true;
    private Boolean isVerified = false;

    private LocalDate dateOfBirth;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserRole> roles;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserAddress> addresses;

    public User() {
    }

    public User(Long userId, String email, String phone, String passwordHash, String firstName, String lastName, GenderEnum gender, Boolean isActive, Boolean isVerified, LocalDate dateOfBirth, List<UserRole> roles, List<UserAddress> addresses) {
        this.userId = userId;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.isActive = isActive;
        this.isVerified = isVerified;
        this.dateOfBirth = dateOfBirth;
        this.roles = roles;
        this.addresses = addresses;
    }


}
