package com.sales.savvy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sales.savvy.entity.OrderDetails;
import com.sales.savvy.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Place Order
    @PostMapping
    public OrderDetails placeOrder(@RequestBody OrderDetails orderDetails) {
        return orderService.placeOrder(orderDetails);
    }
}