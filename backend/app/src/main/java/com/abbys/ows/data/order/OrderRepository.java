package com.abbys.ows.data.order;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByCustomerNameContainingIgnoreCase(String customerName);

    List<Order> findByStatus(OrderStatus status);
}
