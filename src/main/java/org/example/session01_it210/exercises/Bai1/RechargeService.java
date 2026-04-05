package org.example.session01_it210.exercises.Bai1;

import org.springframework.stereotype.Service;

@Service
public class RechargeService {

    private final PaymentGateway gateway;

    public RechargeService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void processRecharge(String username, double amount) {
        gateway.pay(amount);
        System.out.println("Đã cộng " + amount + " vào tài khoản của hội viên: " + username);
    }
}