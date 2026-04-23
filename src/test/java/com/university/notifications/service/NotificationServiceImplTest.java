package com.university.notifications.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.university.notifications.dto.request.CreateNotificationRequest;
import com.university.notifications.dto.response.NotificationResponse;
import com.university.notifications.exception.InvalidNotificationRequestException;
import com.university.notifications.factory.EmailNotificationFactory;
import com.university.notifications.factory.NotificationFactory;
import com.university.notifications.mapper.NotificationMapper;
import com.university.notifications.model.EmailNotification;
import com.university.notifications.model.Notification;
import com.university.notifications.model.enums.NotificationChannel;
import com.university.notifications.model.enums.NotificationStatus;
import com.university.notifications.model.enums.NotificationType;
import com.university.notifications.repository.NotificationRepository;
import com.university.notifications.service.impl.NotificationServiceImpl;
import com.university.notifications.strategy.EmailNotificationSenderStrategy;
import com.university.notifications.strategy.NotificationSenderStrategy;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificationServiceImplTest {

    @Mock
    private NotificationRepository notificationRepository;

    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        NotificationFactory emailFactory = new EmailNotificationFactory();
        NotificationSenderStrategy emailStrategy = new EmailNotificationSenderStrategy();
        notificationService = new NotificationServiceImpl(
                notificationRepository,
                new NotificationMapper(),
                List.of(emailFactory),
                List.of(emailStrategy)
        );
    }

    @Test
    void shouldCreateEmailNotification() {
        CreateNotificationRequest request = new CreateNotificationRequest();
        request.setCode("NOT-100");
        request.setRecipient("Laura Gomez");
        request.setMessage("Se publicaron sus calificaciones.");
        request.setChannel(NotificationChannel.EMAIL);
        request.setType(NotificationType.GRADE_PUBLICATION);
        request.setEmailAddress("laura@universidad.edu.co");
        request.setEmailSubject("Calificaciones disponibles");

        when(notificationRepository.existsByCode("NOT-100")).thenReturn(false);
        when(notificationRepository.save(any(Notification.class))).thenAnswer(invocation -> {
            Notification notification = invocation.getArgument(0);
            notification.setId(1L);
            return notification;
        });

        NotificationResponse response = notificationService.createNotification(request);

        assertEquals("NOT-100", response.getCode());
        assertEquals(NotificationStatus.PENDING, response.getStatus());
        assertEquals("laura@universidad.edu.co", response.getEmailAddress());
        verify(notificationRepository).save(any(Notification.class));
    }

    @Test
    void shouldSendNotificationAndUpdateStatus() {
        EmailNotification notification = new EmailNotification();
        notification.setId(1L);
        notification.setCode("NOT-200");
        notification.setRecipient("Carlos Ruiz");
        notification.setMessage("Recordatorio de pago de matricula.");
        notification.setChannel(NotificationChannel.EMAIL);
        notification.setType(NotificationType.TUITION_PAYMENT_REMINDER);
        notification.setStatus(NotificationStatus.PENDING);
        notification.setEmailAddress("carlos@universidad.edu.co");
        notification.setSubject("Pago de matricula");

        when(notificationRepository.findByCode("NOT-200")).thenReturn(Optional.of(notification));
        when(notificationRepository.save(any(Notification.class))).thenAnswer(invocation -> invocation.getArgument(0));

        NotificationResponse response = notificationService.sendNotification("NOT-200");

        assertEquals(NotificationStatus.SENT, response.getStatus());
        assertEquals("NOT-200", response.getCode());
        verify(notificationRepository).save(notification);
    }

    @Test
    void shouldRejectRequestWithoutEmailAddress() {
        CreateNotificationRequest request = new CreateNotificationRequest();
        request.setCode("NOT-300");
        request.setRecipient("Ana Torres");
        request.setMessage("Confirmacion de inscripcion.");
        request.setChannel(NotificationChannel.EMAIL);
        request.setType(NotificationType.EVENT_ENROLLMENT_CONFIRMATION);
        request.setEmailSubject("Evento academico");

        InvalidNotificationRequestException exception = assertThrows(
                InvalidNotificationRequestException.class,
                () -> notificationService.createNotification(request)
        );

        assertInstanceOf(InvalidNotificationRequestException.class, exception);
        assertEquals("El canal EMAIL requiere emailAddress", exception.getMessage());
    }
}
