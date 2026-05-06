package com.session9_btap4.controller;

import com.session9_btap4.dto.ShopRegistration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("shop") // Lưu object "shop" vào Session của Server
public class ShopRegisterController {

    // Khởi tạo Object shop khi bắt đầu quy trình
    @ModelAttribute("shop")
    public ShopRegistration shopRegistration() {
        return new ShopRegistration();
    }

    // Bước 1: Form thông tin cá nhân
    @GetMapping("/step1")
    public String viewStep1(@ModelAttribute("shop") ShopRegistration shop) {
        return "shop/step1";
    }

    // Bước 2: Form thông tin gian hàng
    @PostMapping("/step2")
    public String viewStep2(@ModelAttribute("shop") ShopRegistration shop) {
        // Dữ liệu từ Bước 1 đã tự động có trong object 'shop'
        return "shop/step2";
    }

    // Bước 3: Xác nhận và Lưu DB
    @PostMapping("/finish")
    public String finishRegistration(
            @ModelAttribute("shop") ShopRegistration shop,
            SessionStatus status // Công cụ dọn dẹp RAM
    ) {
        // 1. Logic lưu vào Database (Giả lập)
        System.out.println("Lưu DB: " + shop.getShopName() + " của " + shop.getOwnerName());

        // 2. GIẢI QUYẾT BẪY TRÀN RAM: Dọn dẹp SessionAttributes
        // Lệnh này sẽ xóa object 'shop' khỏi Session ngay lập tức sau khi hoàn tất
        status.setComplete();

        return "shop/success";
    }
}
