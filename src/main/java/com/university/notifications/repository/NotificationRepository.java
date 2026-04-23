package com.university.notifications.repository;

import com.university.notifications.model.Notification;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    Optional<Notification> findByCode(String code);

    boolean existsByCode(String code);
}
