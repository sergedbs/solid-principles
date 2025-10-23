package org.sergedb.solid.repository;

import org.sergedb.solid.model.Order;

public interface OrderRepository {
    void save(Order order);
    Order findById(String id);
}
