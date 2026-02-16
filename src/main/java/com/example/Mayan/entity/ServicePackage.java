package com.example.Mayan.entity;

import com.example.Mayan.enums.PackageTypeEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ServicePackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long packageId;

    private String packageName;
    private Double basePrice;

    @Enumerated(EnumType.STRING)
    private PackageTypeEnum packageType;

    @ManyToOne
    private ServiceProvider provider;
}

