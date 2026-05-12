package com.sales.savvy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sales.savvy.entity.OrderDetails;
import com.sales.savvy.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // Place Order
    public OrderDetails placeOrder(OrderDetails orderDetails) {

        // Temporary order status
        orderDetails.setOrderStatus("PLACED");

        return orderRepository.save(orderDetails);
    }
}