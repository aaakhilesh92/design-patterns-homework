package com.akhilesh.patterns.adapter;

/**
 * Legacy email service that sends email messages. This class is part of the Adapter design pattern, allowing it to be used with the NotificationService.
 */
public class LegacyEmailService {

    public void sendEmailMessage(String text) {
        System.out.println("Legacy Email: " + text);
    }
}
