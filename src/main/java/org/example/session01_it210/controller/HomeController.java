package org.example.session01_it210.controller;

import org.example.session01_it210.exercises.Bai1.RechargeService;
import org.example.session01_it210.exercises.Bai2.CyberManager;
import org.example.session01_it210.exercises.Bai3.OrderFoodService; // Import service của Bài 3
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = {"/", "/home"})
public class HomeController {

    private final RechargeService rechargeService;
    private final CyberManager cyberManager;
    private final OrderFoodService orderFoodService;

    public HomeController(RechargeService rechargeService, CyberManager cyberManager, OrderFoodService orderFoodService) {
        this.rechargeService = rechargeService;
        this.cyberManager = cyberManager;
        this.orderFoodService = orderFoodService;
    }

    @GetMapping
    public String home() {
        return "home";
    }

    @GetMapping("/bai1")
    @ResponseBody
    public String testBai1() {
        rechargeService.processRecharge("Đoàn Việt Anh", 500000);
        return "Bai1";
    }

    @GetMapping("/bai2")
    @ResponseBody
    public String testBai2() {
        cyberManager.testSessions();
        return "Bai2";
    }

    @GetMapping("/bai3")
    @ResponseBody
    public String testBai3() {

        System.out.println(orderFoodService.order("Đoàn Việt Anh", "Mì xào bò", 1)); // Kịch bản 1: Hết món
        System.out.println(orderFoodService.order("player_ngheo", "Sting", 1));     // Kịch bản 2: Không đủ tiền
        System.out.println(orderFoodService.order("Đoàn Việt Anh", "Sting", 2));    // Kịch bản 3: Thành công


        return "Bai3";
    }
}