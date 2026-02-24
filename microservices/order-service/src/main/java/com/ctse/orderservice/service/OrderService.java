package com.ctse.orderservice.service;

import com.ctse.orderservice.model.Order;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private Map<Long, Order> orderStore = new HashMap<>();
    private Long idCounter = 1L;

    public OrderService() {
        // Initialize with sample data
        Order order1 = new Order(1L, 1L, 2, 1999.98, "PENDING", LocalDateTime.now());
        Order order2 = new Order(2L, 2L, 1, 29.99, "COMPLETED", LocalDateTime.now());
        orderStore.put(1L, order1);
        orderStore.put(2L, order2);
        idCounter = 3L;
    }

    public List<Order> getAllOrders() {
        return new java.util.ArrayList<>(orderStore.values());
    }

    public Order getOrderById(Long id) {
        return orderStore.get(id);
    }

    public Order createOrder(Order order) {
        order.setId(idCounter++);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("PENDING");
        orderStore.put(order.getId(), order);
        return order;
    }

    public Order updateOrder(Long id, Order orderDetails) {
        if (orderStore.containsKey(id)) {
            Order order = orderStore.get(id);
            if (orderDetails.getItemId() != null)
                order.setItemId(orderDetails.getItemId());
            if (orderDetails.getQuantity() != null)
                order.setQuantity(orderDetails.getQuantity());
            if (orderDetails.getTotalPrice() != null)
                order.setTotalPrice(orderDetails.getTotalPrice());
            if (orderDetails.getStatus() != null)
                order.setStatus(orderDetails.getStatus());
            return order;
        }
        return null;
    }

    public boolean deleteOrder(Long id) {
        return orderStore.remove(id) != null;
    }
}
