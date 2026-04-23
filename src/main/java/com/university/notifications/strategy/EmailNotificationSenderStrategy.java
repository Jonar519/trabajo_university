package com.university.notifications.strategy;

import com.university.notifications.exception.NotificationDispatchException;
import com.university.notifications.model.EmailNotification;
import com.university.notifications.model.Notification;
import com.university.notifications.model.enums.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationSenderStrategy implements NotificationSenderStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailNotificationSenderStrategy.class);

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.EMAIL;
    }

    @Override
    public void send(Notification notification) {
        if (!(notification instanceof EmailNotification emailNotification)) {
            throw new NotificationDispatchException("La notificacion no es valida para el canal EMAIL");
        }

        LOGGER.info("Enviando correo a {} con asunto '{}'", emailNotification.getEmailAddress(), emailNotification.getSubject());
    }
}
