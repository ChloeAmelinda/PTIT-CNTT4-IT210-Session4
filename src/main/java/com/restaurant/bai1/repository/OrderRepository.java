package com.restaurant.bai1.repository;

import org.springframework.stereotype.Repository;

@Repository // Thêm Repository để đánh dấu đây là tầng dữ liệu
public class OrderRepository {

    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Thong tin don hang voi ID: " + id;
    }
}