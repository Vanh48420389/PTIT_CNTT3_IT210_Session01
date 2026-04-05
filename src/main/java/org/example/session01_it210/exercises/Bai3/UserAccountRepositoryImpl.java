package org.example.session01_it210.exercises.Bai3;

import org.springframework.stereotype.Repository;

@Repository
public class UserAccountRepositoryImpl implements UserAccountRepository {
    @Override
    public double getBalance(String username) {
        if (username.equals("player_ngheo")) return 10000;
        return 100000;
    }

    @Override
    public void deductBalance(String username, double amount) {
        System.out.println(" [Tài khoản] Đã trừ " + amount + " từ user: " + username);
    }
}