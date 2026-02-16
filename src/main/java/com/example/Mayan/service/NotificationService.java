package com.example.Mayan.service;

import com.example.Mayan.dto.NotificationCreateDTO;
import com.example.Mayan.entity.Notification;
import com.example.Mayan.entity.User;
import com.example.Mayan.enums.NotificationTypeEnum;
import com.example.Mayan.repository.NotificationRepository;
import com.example.Mayan.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repo;
    private final UserRepository userRepo;

    public Notification create(NotificationCreateDTO dto) {

        User user = userRepo.findById(dto.userId)
                .orElseThrow(() -> new RuntimeException("Invalid User"));

        Notification n = Notification.builder()
                .notificationType(NotificationTypeEnum.valueOf(dto.notificationType))
                .title(dto.title)
                .message(dto.message)
                .isRead(false)
                .user(user)
                .build();

        return repo.save(n);
    }

    public List<Notification> getAll() {
        return repo.findAll();
    }

    public Notification getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
    }

    public Notification markRead(Long id) {
        Notification n = getById(id);
        n.setIsRead(true);
        n.setReadAt(LocalDateTime.now());
        return repo.save(n);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

