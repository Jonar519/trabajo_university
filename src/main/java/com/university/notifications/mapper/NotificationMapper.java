package com.university.notifications.mapper;

import com.university.notifications.dto.response.NotificationResponse;
import com.university.notifications.model.EmailNotification;
import com.university.notifications.model.Notification;
import com.university.notifications.model.PushNotification;
import com.university.notifications.model.SmsNotification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponse toResponse(Notification notification) {
        NotificationResponse response = new NotificationResponse();
        response.setId(notification.getId());
        response.setCode(notification.getCode());
        response.setRecipient(notification.getRecipient());
        response.setMessage(notification.getMessage());
        response.setSentAt(notification.getSentAt());
        response.setStatus(notification.getStatus());
        response.setChannel(notification.getChannel());
        response.setType(notification.getType());

        if (notification instanceof EmailNotification emailNotification) {
            response.setEmailAddress(emailNotification.getEmailAddress());
            response.setEmailSubject(emailNotification.getSubject());
        }

        if (notification instanceof SmsNotification smsNotification) {
            response.setPhoneNumber(smsNotification.getPhoneNumber());
        }

        if (notification instanceof PushNotification pushNotification) {
            response.setDeviceToken(pushNotification.getDeviceToken());
            response.setPushTitle(pushNotification.getTitle());
        }

        return response;
    }
}
