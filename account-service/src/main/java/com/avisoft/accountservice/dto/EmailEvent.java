package com.avisoft.accountservice.dto;

import java.time.Instant;

public class EmailEvent {
    private String to;
    private String subject;
    private String body;
    private String source;
    private Instant timestamp;

    public EmailEvent() {
    }

    public EmailEvent(String to, String subject, String body, String source, Instant timestamp) {
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.source = source;
        this.timestamp = timestamp;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
