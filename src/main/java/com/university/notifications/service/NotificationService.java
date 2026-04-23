package com.university.notifications.service;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.dto.response.NotificationResponse;
import java.util.List;

public interface NotificationService {

    NotificationResponse createNotification(CreateNotificationRequest request);

    List<NotificationResponse> getAllNotifications();

    NotificationResponse sendNotification(String code);
}
