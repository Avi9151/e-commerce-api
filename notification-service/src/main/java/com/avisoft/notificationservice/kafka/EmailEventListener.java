package com.avisoft.notificationservice.kafka;

import com.avisoft.notificationservice.dto.EmailEvent;
import com.avisoft.notificationservice.service.EmailSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailEventListener {
    private static final Logger log = LoggerFactory.getLogger(EmailEventListener.class);

    private final EmailSender emailSender;
    private final String topic;

    public EmailEventListener(EmailSender emailSender,
                              @Value("${app.kafka.topic:email-notifications}") String topic) {
        this.emailSender = emailSender;
        this.topic = topic;
    }

    @KafkaListener(topics = "#{'${app.kafka.topic:email-notifications}'}", groupId = "notification-service")
    public void listen(@Payload EmailEvent event) {
        log.info("Received email event from {} for {}", event.getSource(), event.getTo());
        emailSender.send(event.getTo(), event.getSubject(), event.getBody());
    }
}
