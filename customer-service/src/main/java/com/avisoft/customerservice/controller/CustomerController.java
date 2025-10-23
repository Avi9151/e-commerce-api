package com.avisoft.customerservice.controller;

import com.avisoft.customerservice.dto.CustomerUpdateRequest;
import com.avisoft.customerservice.dto.EmailEvent;
import com.avisoft.customerservice.kafka.EmailEventProducer;
import jakarta.validation.Valid;
import java.time.Instant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final EmailEventProducer producer;

    public CustomerController(EmailEventProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/update")
    public ResponseEntity<String> update(@Valid @RequestBody CustomerUpdateRequest request) {
        // pretend to update customer, then publish event for profile update email
        EmailEvent event = new EmailEvent(
                request.getEmail(),
                "Profile Updated",
                "Hi " + request.getName() + ", your profile was updated.",
                "customer-service",
                Instant.now()
        );
        producer.send(event);
        return ResponseEntity.ok("Customer updated and email event queued");
    }
}
