package org.example.session01_it210.exercises.Bai1;

import org.springframework.stereotype.Service;

@Service
public class InternalPaymentGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Thực hiện trừ tiền " + amount + " qua hệ thống nội bộ");
    }
}
//Điểm sai: Đã loại bỏ hoàn toàn dòng lệnh this.gateway = new InternalPaymentGateway(); (Tự khởi tạo thủ công).
//
//Giải thích: Đã hiểu được việc dùng từ khóa new gây ra tình trạng Tight Coupling (ghép nối chặt chẽ) và vi phạm Inversion of Control (IoC).
