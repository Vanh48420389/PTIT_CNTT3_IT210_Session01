package org.example.session01_it210.exercises.Bai4;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender emailSender;
    private final NotificationSender smsSender;

    public NotificationService(
            @Qualifier("emailSender") NotificationSender emailSender,
            @Qualifier("smsSender") NotificationSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void notifyRechargeSuccess(String username, double amount) {
        String msg = "Tài khoản của bạn đã được nạp " + amount + " VNĐ.";

        emailSender.send(msg, username);

        try {
            smsSender.send(msg, username);
        } catch (Exception e) {
            System.err.println("[HỆ THỐNG CẢNH BÁO] Gửi SMS thất bại cho " + username + " - Chi tiết: " + e.getMessage());
            System.out.println("-> Luồng chính vẫn tiếp tục, không làm gián đoạn trải nghiệm của khách hàng.");
        }
    }
}