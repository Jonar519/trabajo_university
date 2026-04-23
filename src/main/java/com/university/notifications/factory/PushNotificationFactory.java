package com.university.notifications.factory;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.exception.InvalidNotificationRequestException;
import com.university.notifications.model.Notification;
import com.university.notifications.model.PushNotification;
import com.university.notifications.model.enums.NotificationChannel;
import com.university.notifications.model.enums.NotificationStatus;
import org.springframework.stereotype.Component;

@Component
public class PushNotificationFactory implements NotificationFactory {

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.PUSH;
    }

    @Override
    public Notification create(CreateNotificationRequest request) {
        if (request.getDeviceToken() == null || request.getDeviceToken().isBlank()) {
            throw new InvalidNotificationRequestException("El canal PUSH requiere deviceToken");
        }
        if (request.getPushTitle() == null || request.getPushTitle().isBlank()) {
            throw new InvalidNotificationRequestException("El canal PUSH requiere pushTitle");
        }

        PushNotification notification = new PushNotification();
        notification.setCode(request.getCode());
        notification.setRecipient(request.getRecipient());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        notification.setType(request.getType());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setDeviceToken(request.getDeviceToken());
        notification.setTitle(request.getPushTitle());
        return notification;
    }
}
