package org.example.session01_it210.exercises.Bai3;

import org.springframework.stereotype.Repository;

@Repository
public class InventoryRepositoryImpl implements InventoryRepository {
    @Override
    public int getStock(String foodName) {
        if (foodName.equals("Mì xào bò")) return 0;
        if (foodName.equals("Sting")) return 50;
        return 10;
    }

    @Override
    public double getPrice(String foodName) {
        if (foodName.equals("Sting")) return 15000;
        return 30000;
    }

    @Override
    public void deductStock(String foodName, int quantity) {
        System.out.println("-> [Kho] Đã trừ " + quantity + " phần " + foodName);
    }
}