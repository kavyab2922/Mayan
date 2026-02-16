package com.example.Mayan.controller;

import com.example.Mayan.dto.SettingCreateDTO;
import com.example.Mayan.entity.SystemSetting;
import com.example.Mayan.service.SystemSettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/settings")
@RequiredArgsConstructor
public class SystemSettingController {

    private final SystemSettingService service;

    @PostMapping
    public SystemSetting create(@RequestBody SettingCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<SystemSetting> getAll() {
        return service.getAll();
    }

    @GetMapping("/{key}")
    public SystemSetting getByKey(@PathVariable String key) {
        return service.getByKey(key);
    }

    @PutMapping("/{id}")
    public SystemSetting update(@PathVariable Integer id,
                                @RequestBody SettingCreateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}

