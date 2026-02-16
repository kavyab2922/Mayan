package com.example.Mayan.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class SettingCreateDTO {
    public String settingKey;
    public String settingValue;
    public String settingType;
    public Boolean isPublic;

    public SettingCreateDTO() {
    }

    public SettingCreateDTO(String settingKey, String settingValue, String settingType, Boolean isPublic) {
        this.settingKey = settingKey;
        this.settingValue = settingValue;
        this.settingType = settingType;
        this.isPublic = isPublic;
    }


}

