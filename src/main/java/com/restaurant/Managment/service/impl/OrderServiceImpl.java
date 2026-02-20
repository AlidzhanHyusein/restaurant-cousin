package com.restaurant.Managment.service.impl;

import com.restaurant.Managment.entity.Customer;
import com.restaurant.Managment.entity.Order;
import com.restaurant.Managment.entity.OrderItem;
import com.restaurant.Managment.entity.OrderStatus;
import com.restaurant.Managment.exception.ResourceNotFoundException;
import com.restaurant.Managment.repository.OrderItemRepository;
import com.restaurant.Managment.repository.OrderRepository;
import com.restaurant.Managment.service.CustomerService;
import com.restaurant.Managment.service.OrderService;
import com.restaurant.Managment.service.TableSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final OrderItemRepository orderItemRepository;
    @Override
    public Order createOrder(Long customerId) {

        Customer customer = customerService.getCustomerById(customerId);

        String orderNumber = generateOrderNumber();

        Order order = Order.builder()
                .orderNumber(orderNumber)
                .customer(customer)
                .status(OrderStatus.PENDING)
                .totalAmount(BigDecimal.ZERO)
                .build();


        return orderRepository.save(order);
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Тази поръчка не съществува"));
    }

    @Override
    public List<Order> getOrdersByCustomerId(Long customerId) {
        Customer customer = customerService.getCustomerById(customerId);
        return orderRepository.findByCustomerId(customerId);
    }

    @Override
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order orderToUpdate = getOrderById(orderId);
        orderToUpdate.setStatus(newStatus);
        return orderRepository.save(orderToUpdate);
    }

    @Override
    public Order cancelOrder(Long orderId) {
        Order orderToCancel = getOrderById(orderId);
        orderToCancel.setStatus(OrderStatus.CANCELLED);
        return orderRepository.save(orderToCancel);
    }

    @Override
    public Order recalculateOrderTotal(Long orderId) {

        List<OrderItem> orderItems = orderItemRepository.findByOrderId(orderId);

        BigDecimal total = orderItems.stream().map(OrderItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);

        Order orderToUpdate = getOrderById(orderId);
        orderToUpdate.setTotalAmount(total);
        return orderRepository.save(orderToUpdate);
    }

    @Override
    public void deleteOrder(Long orderId) {
        Order orderToDelete = getOrderById(orderId);
        orderRepository.delete(orderToDelete);
    }

    private String generateOrderNumber(){
        long count = orderRepository.count();
        return String.format("ORD-%03d",count+1);
    }
}
