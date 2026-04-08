package com.restaurant.bai2.controller;

import com.restaurant.bai1.service.OrderService; // dùng Service bài 1
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MenuController {

    private final OrderService orderService;

    @Autowired
    public MenuController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Giữ lại đoạn code cũ của bài 1
    @GetMapping("/bai2/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    // bài 2: Xử lý bẫy tham số
    @GetMapping("/bai2/menu")
    @ResponseBody
    public String getMenu(
            @RequestParam(value = "category", required = false, defaultValue = "chay") String category) {
        // Logic xử lý: Nếu không có ?category=... thì category sẽ là "chay"
        return "Thực đơn loại: " + category;
    }
}

// code gây lỗi 400
//package com.restaurant.bai2.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//@Controller
//public class MenuController {
//
//    @GetMapping("/bai2/menu")
//    @ResponseBody
//    public String getMenu(@RequestParam("category") String category) {
//        return "Thực đơn loại: " + category;
//    }
//}