package com.university.notifications.factory;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.exception.InvalidNotificationRequestException;
import com.university.notifications.model.Notification;
import com.university.notifications.model.SmsNotification;
import com.university.notifications.model.enums.NotificationChannel;
import com.university.notifications.model.enums.NotificationStatus;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationFactory implements NotificationFactory {

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.SMS;
    }

    @Override
    public Notification create(CreateNotificationRequest request) {
        if (request.getPhoneNumber() == null || request.getPhoneNumber().isBlank()) {
            throw new InvalidNotificationRequestException("El canal SMS requiere phoneNumber");
        }

        SmsNotification notification = new SmsNotification();
        notification.setCode(request.getCode());
        notification.setRecipient(request.getRecipient());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        notification.setType(request.getType());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setPhoneNumber(request.getPhoneNumber());
        return notification;
    }
}
