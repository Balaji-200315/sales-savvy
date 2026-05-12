package com.sales.savvy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sales.savvy.entity.OrderDetails;

public interface OrderRepository extends JpaRepository<OrderDetails, Long> {

}