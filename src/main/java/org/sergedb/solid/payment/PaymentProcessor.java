package org.sergedb.solid.payment;

import org.sergedb.solid.model.Order;

public interface PaymentProcessor {
    void processPayment(Order order);
}
