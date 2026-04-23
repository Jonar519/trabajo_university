package com.university.notifications.factory;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.exception.InvalidNotificationRequestException;
import com.university.notifications.model.EmailNotification;
import com.university.notifications.model.Notification;
import com.university.notifications.model.enums.NotificationChannel;
import com.university.notifications.model.enums.NotificationStatus;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationFactory implements NotificationFactory {

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.EMAIL;
    }

    @Override
    public Notification create(CreateNotificationRequest request) {
        if (request.getEmailAddress() == null || request.getEmailAddress().isBlank()) {
            throw new InvalidNotificationRequestException("El canal EMAIL requiere emailAddress");
        }
        if (request.getEmailSubject() == null || request.getEmailSubject().isBlank()) {
            throw new InvalidNotificationRequestException("El canal EMAIL requiere emailSubject");
        }

        EmailNotification notification = new EmailNotification();
        notification.setCode(request.getCode());
        notification.setRecipient(request.getRecipient());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        notification.setType(request.getType());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setEmailAddress(request.getEmailAddress());
        notification.setSubject(request.getEmailSubject());
        return notification;
    }
}
