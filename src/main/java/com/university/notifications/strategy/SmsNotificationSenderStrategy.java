package com.university.notifications.strategy;

import com.university.notifications.exception.NotificationDispatchException;
import com.university.notifications.model.Notification;
import com.university.notifications.model.SmsNotification;
import com.university.notifications.model.enums.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationSenderStrategy implements NotificationSenderStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(SmsNotificationSenderStrategy.class);

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.SMS;
    }

    @Override
    public void send(Notification notification) {
        if (!(notification instanceof SmsNotification smsNotification)) {
            throw new NotificationDispatchException("La notificacion no es valida para el canal SMS");
        }

        LOGGER.info("Enviando SMS al numero {}", smsNotification.getPhoneNumber());
    }
}
