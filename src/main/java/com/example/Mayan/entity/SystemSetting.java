package com.example.Mayan.entity;

import com.example.Mayan.enums.SettingTypeEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "system_settings")
public class SystemSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer settingId;

    private String settingKey;
    private String settingValue;

    @Enumerated(EnumType.STRING)
    private SettingTypeEnum settingType;

    private String description;
    private Boolean isPublic;
}

