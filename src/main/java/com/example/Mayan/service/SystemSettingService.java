package com.example.Mayan.service;

import com.example.Mayan.dto.SettingCreateDTO;
import com.example.Mayan.entity.SystemSetting;
import com.example.Mayan.enums.SettingTypeEnum;
import com.example.Mayan.repository.SystemSettingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SystemSettingService {

    private final SystemSettingRepository repo;

    public SystemSetting create(SettingCreateDTO dto) {
        SystemSetting s = SystemSetting.builder()
                .settingKey(dto.settingKey)
                .settingValue(dto.settingValue)
                .settingType(SettingTypeEnum.valueOf(dto.settingType))
                .isPublic(dto.isPublic)
                .build();

        return repo.save(s);
    }

    public List<SystemSetting> getAll() {
        return repo.findAll();
    }

    public SystemSetting getByKey(String key) {
        return repo.findBySettingKey(key)
                .orElseThrow(() -> new RuntimeException("Setting not found"));
    }

    public SystemSetting update(Integer id, SettingCreateDTO dto) {
        SystemSetting s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Setting not found"));

        s.setSettingValue(dto.settingValue);
        return repo.save(s);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

