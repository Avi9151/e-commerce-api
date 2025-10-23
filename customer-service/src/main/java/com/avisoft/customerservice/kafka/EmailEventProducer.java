package com.avisoft.customerservice.kafka;

import com.avisoft.customerservice.dto.EmailEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailEventProducer {
    private final KafkaTemplate<String, EmailEvent> kafkaTemplate;
    private final String topic;

    public EmailEventProducer(KafkaTemplate<String, EmailEvent> kafkaTemplate,
                              @Value("${app.kafka.topic:email-notifications}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void send(EmailEvent event) {
        kafkaTemplate.send(topic, event.getTo(), event);
    }
}
