package com.shoppingsystem.repository;

import com.shoppingsystem.entity.Order;
import com.shoppingsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreateTimeDesc(User user);
}
