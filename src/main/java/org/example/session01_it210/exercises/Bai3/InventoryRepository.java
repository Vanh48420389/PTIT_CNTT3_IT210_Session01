package org.example.session01_it210.exercises.Bai3;

public interface InventoryRepository {
    int getStock(String foodName);
    double getPrice(String foodName);
    void deductStock(String foodName, int quantity);
}

