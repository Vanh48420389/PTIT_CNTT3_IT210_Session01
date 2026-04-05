package org.example.session01_it210.exercises.Bai4;

import org.springframework.stereotype.Component;

@Component("smsSender")
public class SmsSenderImpl implements NotificationSender {
    @Override
    public void send(String message, String toUser) {
        throw new RuntimeException("LỖI MẠNG: Không thể kết nối đến nhà mạng viễn thông!");
    }
}