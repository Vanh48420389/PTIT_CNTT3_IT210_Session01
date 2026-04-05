package org.example.session01_it210.exercises.Bai4;

import org.springframework.stereotype.Component;

@Component("emailSender")
public class EmailSenderImpl implements NotificationSender {
    @Override
    public void send(String message, String toUser) {
        System.out.println("[Email] Gửi tới " + toUser + ": " + message);
    }
}