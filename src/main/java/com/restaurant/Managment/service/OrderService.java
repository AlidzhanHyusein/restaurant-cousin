package com.restaurant.Managment.service;

import com.restaurant.Managment.entity.Order;
import com.restaurant.Managment.entity.OrderStatus;

import java.math.BigDecimal;
import java.util.List;

public interface OrderService {

    Order createOrder(Long customerId);

    Order getOrderById(Long id);

    List<Order> getOrdersByCustomerId(Long customerId);

    Order updateOrderStatus(Long orderId, OrderStatus newStatus);

    Order cancelOrder(Long orderId);

    Order recalculateOrderTotal(Long orderId);

    void deleteOrder(Long orderId);
}