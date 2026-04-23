package com.university.notifications.strategy;

import com.university.notifications.exception.NotificationDispatchException;
import com.university.notifications.model.Notification;
import com.university.notifications.model.PushNotification;
import com.university.notifications.model.enums.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PushNotificationSenderStrategy implements NotificationSenderStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(PushNotificationSenderStrategy.class);

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.PUSH;
    }

    @Override
    public void send(Notification notification) {
        if (!(notification instanceof PushNotification pushNotification)) {
            throw new NotificationDispatchException("La notificacion no es valida para el canal PUSH");
        }

        LOGGER.info("Enviando notificacion push al dispositivo {} con titulo '{}'", pushNotification.getDeviceToken(), pushNotification.getTitle());
    }
}
