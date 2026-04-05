package org.example.session01_it210.exercises.Bai3;

import org.springframework.stereotype.Service;

@Service
public class OrderFoodService {

    private final InventoryRepository inventoryRepo;
    private final UserAccountRepository accountRepo;

    public OrderFoodService(InventoryRepository inventoryRepo, UserAccountRepository accountRepo) {
        this.inventoryRepo = inventoryRepo;
        this.accountRepo = accountRepo;
    }

    public String order(String username, String foodName, int quantity) {
        System.out.println("\n--- Bắt đầu xử lý đơn hàng cho " + username + " ---");

        int currentStock = inventoryRepo.getStock(foodName);
        if (currentStock < quantity) {
            return "Thất bại: Món '" + foodName + "' đã hết hoặc không đủ số lượng!";
        }

        double price = inventoryRepo.getPrice(foodName);
        double totalCost = price * quantity;
        double currentBalance = accountRepo.getBalance(username);

        if (currentBalance < totalCost) {
            return "Thất bại: Số dư tài khoản không đủ. Cần " + totalCost + " nhưng bạn chỉ có " + currentBalance;
        }

        inventoryRepo.deductStock(foodName, quantity);
        accountRepo.deductBalance(username, totalCost);

        return "Thành công: Đã đặt " + quantity + " " + foodName + ". Sẽ mang ra ngay!";
    }
}