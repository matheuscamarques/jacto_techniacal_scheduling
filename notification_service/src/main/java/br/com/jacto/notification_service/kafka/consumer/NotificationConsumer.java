package br.com.jacto.notification_service.kafka.consumer;

import br.com.jacto.notification_service.service.NotificationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class NotificationConsumer {

    private static final Logger log = LoggerFactory.getLogger(NotificationConsumer.class);

    @Autowired
    private NotificationService notificationService;

    @KafkaListener(topics = "appointment.reminder", groupId = "notification-group")
    public void listenAppointmentReminder(String message) {
        log.info("Received appointment reminder: {}", message);
        try {
            // Assuming the message format is "recipient,subject,body"
            String[] parts = message.split(",", 3);
            if (parts.length == 3) {
                String recipient = parts[0].trim();
                String subject = parts[1].trim();
                String body = parts[2].trim();
                notificationService.sendNotification(recipient, subject, body);
            } else {
                log.warn("Invalid message format for appointment reminder: {}", message);
            }
        } catch (Exception e) {
            log.error("Error processing appointment reminder message: {}", message, e);
        }
    }
}
