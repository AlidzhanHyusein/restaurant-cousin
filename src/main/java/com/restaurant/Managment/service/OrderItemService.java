package com.restaurant.Managment.service;

import com.restaurant.Managment.entity.OrderItem;

import java.util.List;

public interface OrderItemService {

    OrderItem addItemToOrder(Long orderId, Long menuItemId, Integer quantity);

    OrderItem getOrderItemById(Long id);

    List<OrderItem> getOrderItemsByOrderId(Long orderId);

    OrderItem updateOrderItemQuantity(Long orderItemId, Integer newQuantity);

    void removeItemFromOrder(Long orderItemId);
}