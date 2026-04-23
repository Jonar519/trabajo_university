package com.university.notifications.strategy;

import com.university.notifications.model.Notification;
import com.university.notifications.model.enums.NotificationChannel;

public interface NotificationSenderStrategy {

    NotificationChannel supports();

    void send(Notification notification);
}
