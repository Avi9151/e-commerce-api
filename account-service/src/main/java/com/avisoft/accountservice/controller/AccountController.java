package com.avisoft.accountservice.controller;

import com.avisoft.accountservice.dto.EmailEvent;
import com.avisoft.accountservice.dto.RegisterRequest;
import com.avisoft.accountservice.kafka.EmailEventProducer;
import jakarta.validation.Valid;
import java.time.Instant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final EmailEventProducer producer;

    public AccountController(EmailEventProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request) {
        // pretend to create account, then publish event for welcome email
        EmailEvent event = new EmailEvent(
                request.getEmail(),
                "Welcome to Our App",
                "Hello " + request.getName() + ", thanks for registering!",
                "account-service",
                Instant.now()
        );
        producer.send(event);
        return ResponseEntity.ok("Account registered and email event queued");
    }
}
