package com.university.notifications.factory;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.model.Notification;
import com.university.notifications.model.enums.NotificationChannel;

public interface NotificationFactory {

    NotificationChannel supports();

    Notification create(CreateNotificationRequest request);
}
