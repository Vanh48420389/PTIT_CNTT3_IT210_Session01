package org.example.session01_it210.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("Cyber Đoàn Việt Anh")
    private String branchName;

    @Value("Hoạt động 24/7")
    private String openingHour;
    public void printSystemInfo() {
        System.out.println("=== THÔNG TIN CẤU HÌNH HỆ THỐNG ===");
        System.out.println("Tên chi nhánh : " + branchName);
        System.out.println("Giờ hoạt động : " + openingHour);
        System.out.println("===================================");
    }
}