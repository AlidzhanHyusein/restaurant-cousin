package com.restaurant.Managment.controller;

import com.restaurant.Managment.entity.OrderItem;
import com.restaurant.Managment.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
@RequiredArgsConstructor
public class OrderItemController {

    private final OrderItemService orderItemService;

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long id){
        OrderItem orderItem = orderItemService.getOrderItemById(id);
        return ResponseEntity.ok(orderItem);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItem>> getOrderItemsByOrderId(@PathVariable Long orderId){
        List<OrderItem> orderItems = orderItemService.getOrderItemsByOrderId(orderId);
        return ResponseEntity.ok(orderItems);
    }

    @PostMapping
    public ResponseEntity<OrderItem> addItemToOrder(@RequestParam Long orderId,@RequestParam Long menuItemId , @RequestParam Integer quantity){
        OrderItem orderItem1 = orderItemService.addItemToOrder(orderId,menuItemId,quantity);
        return ResponseEntity.ok(orderItem1);
    }

    @PutMapping("/{id}/quantity")
    public ResponseEntity<OrderItem> updateOrderItemQuantity(@PathVariable Long id,@RequestParam Integer quantity){
        OrderItem orderItem = orderItemService.updateOrderItemQuantity(id,quantity);
        return ResponseEntity.ok(orderItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrderItem(@PathVariable Long id){
        orderItemService.removeItemFromOrder(id);
        return ResponseEntity.noContent().build();
    }
}
