package br.com.jacto.auth_service.events;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import br.com.jacto.common.events.UserCreatedEvent;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserEventPublisher {

    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

    @Value("${app.kafka.topic.user-created}")
    private String userCreatedTopic;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publishUserCreatedEvent(UserCreatedEvent event) {
        log.info("Publishing event for user creation: {}", event.getUserId());
        kafkaTemplate.send(userCreatedTopic, event);
    }
}