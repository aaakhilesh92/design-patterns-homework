package com.akhilesh.patterns.adapter;

public class EmailNotificationAdapter implements NotificationService {

    private final LegacyEmailService emailService;

    public EmailNotificationAdapter(
            LegacyEmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public void send(String message) {
        emailService.sendEmailMessage(message);
    }
}
