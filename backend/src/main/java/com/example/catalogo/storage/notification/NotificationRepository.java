package com.example.catalogo.storage.notification;

import com.example.catalogo.notification.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserIdAndIsReadOrderByCreatedAtDesc(Long userId, boolean isRead);

    List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
}
