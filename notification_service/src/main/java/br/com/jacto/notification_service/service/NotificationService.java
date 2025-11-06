package br.com.jacto.notification_service.service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void sendNotification(String recipient, String subject, String body) {
        log.info("Sending notification to {} with subject: {} and body: {}", recipient, subject, body);
        // In a real application, this would involve sending emails, push notifications, etc.
        // For now, we just log the action.
    }
}
