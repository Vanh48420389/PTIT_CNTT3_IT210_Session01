package org.example.session01_it210.exercises.Bai3;

public interface UserAccountRepository {
    double getBalance(String username);
    void deductBalance(String username, double amount);
}
