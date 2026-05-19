package com.example.bai02.service;

import com.example.bai02.dto.OrderRequest;
import com.example.bai02.model.Order;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    public Order createOrder(OrderRequest request) {
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setCustomerName(request.getCustomerName());
        order.setAddress(request.getAddress());
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        return order;
    }
}
