package com.shoppingsystem.service;

import com.shoppingsystem.entity.CartItem;
import com.shoppingsystem.entity.Order;
import com.shoppingsystem.entity.User;
import com.shoppingsystem.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository, CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
    }

    public Order createOrderFromCart(User user) {
        List<CartItem> cartItems = cartService.getCartItems(user);

        if (cartItems == null || cartItems.isEmpty()) {
            throw new RuntimeException("购物车为空，无法下单");
        }

        Double totalAmount = cartService.getCartTotal(user);

        String orderNumber = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Order order = new Order();
        order.setOrderNumber(orderNumber);
        order.setTotalAmount(totalAmount);
        order.setCreateTime(LocalDateTime.now());
        order.setStatus(Order.Status.PENDING);
        order.setUser(user);

        Order savedOrder = orderRepository.save(order);

        cartService.clearCart(user);

        return savedOrder;
    }

    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUserOrderByCreateTimeDesc(user);
    }
}
