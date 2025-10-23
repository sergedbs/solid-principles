package org.sergedb.solid.repository;

import org.sergedb.solid.model.Order;

import java.util.HashMap;
import java.util.Map;

public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> orders = new HashMap<>();

    @Override
    public void save(Order order) {
        orders.put(order.getId(), order);
        System.out.println("Order saved: " + order);
    }

    @Override
    public Order findById(String id) {
        return orders.get(id);
    }
}
