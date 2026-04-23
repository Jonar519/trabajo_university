package com.university.notifications.service.impl;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.dto.response.NotificationResponse;
import com.university.notifications.exception.InvalidNotificationRequestException;
import com.university.notifications.exception.ResourceNotFoundException;
import com.university.notifications.factory.NotificationFactory;
import com.university.notifications.mapper.NotificationMapper;
import com.university.notifications.model.Notification;
import com.university.notifications.model.enums.NotificationChannel;
import com.university.notifications.model.enums.NotificationStatus;
import com.university.notifications.repository.NotificationRepository;
import com.university.notifications.service.NotificationService;
import com.university.notifications.strategy.NotificationSenderStrategy;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationServiceImpl.class);

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;
    private final Map<NotificationChannel, NotificationFactory> factories;
    private final Map<NotificationChannel, NotificationSenderStrategy> strategies;

    public NotificationServiceImpl(NotificationRepository notificationRepository,
                                   NotificationMapper notificationMapper,
                                   List<NotificationFactory> factories,
                                   List<NotificationSenderStrategy> strategies) {
        this.notificationRepository = notificationRepository;
        this.notificationMapper = notificationMapper;
        this.factories = new EnumMap<>(NotificationChannel.class);
        this.strategies = new EnumMap<>(NotificationChannel.class);
        factories.forEach(factory -> this.factories.put(factory.supports(), factory));
        strategies.forEach(strategy -> this.strategies.put(strategy.supports(), strategy));
    }

    @Override
    public NotificationResponse createNotification(CreateNotificationRequest request) {
        if (notificationRepository.existsByCode(request.getCode())) {
            throw new InvalidNotificationRequestException("Ya existe una notificacion con el codigo " + request.getCode());
        }

        NotificationFactory factory = factories.get(request.getChannel());
        if (factory == null) {
            throw new InvalidNotificationRequestException("No existe una fabrica configurada para el canal " + request.getChannel());
        }

        Notification notification = factory.create(request);
        Notification savedNotification = notificationRepository.save(notification);
        LOGGER.info("Notificacion {} creada para el canal {}", savedNotification.getCode(), savedNotification.getChannel());
        return notificationMapper.toResponse(savedNotification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getAllNotifications() {
        return notificationRepository.findAll()
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }

    @Override
    public NotificationResponse sendNotification(String code) {
        Notification notification = notificationRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la notificacion con codigo " + code));

        NotificationSenderStrategy strategy = strategies.get(notification.getChannel());
        if (strategy == null) {
            throw new InvalidNotificationRequestException("No existe una estrategia configurada para el canal " + notification.getChannel());
        }

        try {
            strategy.send(notification);
            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());
            LOGGER.info("Notificacion {} enviada correctamente", notification.getCode());
        } catch (RuntimeException ex) {
            notification.setStatus(NotificationStatus.FAILED);
            notificationRepository.save(notification);
            LOGGER.error("Fallo el envio de la notificacion {}", notification.getCode(), ex);
            throw ex;
        }

        Notification updatedNotification = notificationRepository.save(notification);
        return notificationMapper.toResponse(updatedNotification);
    }
}
