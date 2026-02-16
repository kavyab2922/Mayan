package com.example.Mayan.entity;

import com.example.Mayan.enums.NotificationTypeEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    @Enumerated(EnumType.STRING)
    private NotificationTypeEnum notificationType;

    private String title;
    private String message;

    private String entityType;
    private Long entityId;

    private Boolean isRead;
    private LocalDateTime readAt;

    @ManyToOne
    private User user;
}
