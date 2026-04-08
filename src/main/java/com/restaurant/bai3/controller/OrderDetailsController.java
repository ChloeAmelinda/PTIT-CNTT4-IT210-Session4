package com.restaurant.bai3.controller;

import com.restaurant.bai1.service.OrderService; // dùng lại service của bài 1 để lấy thông tin đơn hàng
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OrderDetailsController {

    private final OrderService orderService;

    @Autowired
    public OrderDetailsController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Lấy chi tiết đơn hàng theo ID từ URL
     * Sử dụng @PathVariable để ánh xạ {id} từ URL vào biến java
     */
    @GetMapping("/bai3/orders/{id}")
    @ResponseBody
    public String getOrderDetails(@PathVariable("id") Long id) {
        String result = orderService.getOrderById(id);
        return "<h3>Thông tin hệ thống</h3>" +
                "Chi tiết đơn hàng số: <span style='color:red'>" + id + "</span><br>" +
                "Trạng thái: " + result;
    }
}