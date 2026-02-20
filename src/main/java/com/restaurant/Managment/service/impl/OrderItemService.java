package com.restaurant.Managment.service.impl;

import com.restaurant.Managment.entity.MenuItem;
import com.restaurant.Managment.entity.Order;
import com.restaurant.Managment.entity.OrderItem;
import com.restaurant.Managment.exception.BusinessRuleException;
import com.restaurant.Managment.exception.InvalidOperationException;
import com.restaurant.Managment.exception.ResourceNotFoundException;
import com.restaurant.Managment.repository.OrderItemRepository;
import com.restaurant.Managment.service.MenuItemService;
import com.restaurant.Managment.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemService implements com.restaurant.Managment.service.OrderItemService {


    private final OrderItemRepository orderItemRepository;
    private final OrderService orderService;
    private final MenuItemService menuItemService;

    @Override
    public OrderItem addItemToOrder(Long orderId, Long menuItemId, Integer quantity) {

        Order order = orderService.getOrderById(orderId);
        MenuItem menuItem = menuItemService.getMenuItemById(menuItemId);
        if(quantity <= 0){
            throw new BusinessRuleException("Количеството трябва да е повече от 0");
        }

        BigDecimal subtotal = menuItem.getPrice().multiply(BigDecimal.valueOf(quantity));

        OrderItem orderItem = OrderItem.builder()
                .order(order)
                .menuItem(menuItem)
                .quantity(quantity)
                .unitPrice(menuItem.getPrice())
                .subtotal(subtotal)
                .build();

        orderService.recalculateOrderTotal(orderId);

        return orderItemRepository.save(orderItem);
    }

    @Override
    public OrderItem getOrderItemById(Long id) {
        return orderItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Няма такъв продукт"));
    }

    @Override
    public List<OrderItem> getOrderItemsByOrderId(Long orderId) {
       return orderItemRepository.findByOrderId(orderId);
    }

    @Override
    public OrderItem updateOrderItemQuantity(Long orderItemId, Integer newQuantity) {

        if(newQuantity <= 0){
            throw new BusinessRuleException("Количеството трябва да е повече от 0");
        }

        OrderItem orderItem = getOrderItemById(orderItemId);

        BigDecimal newSubtotal = orderItem.getUnitPrice()
                .multiply(BigDecimal.valueOf(newQuantity));

        orderItem.setQuantity(newQuantity);
        orderItem.setSubtotal(newSubtotal);

        OrderItem updated = orderItemRepository.save(orderItem);

        orderService.recalculateOrderTotal(orderItem.getOrder().getId());

        return updated;
    }

    @Override
    public void removeItemFromOrder(Long orderItemId) {
        OrderItem orderItemToDelete = getOrderItemById(orderItemId);
        Long orderId = orderItemToDelete.getOrder().getId();
        orderItemRepository.delete(orderItemToDelete);
        orderService.recalculateOrderTotal(orderId);
    }
}
