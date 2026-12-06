package com.enset.orderservice.query.dao;

import com.enset.orderservice.query.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, String> {
}
