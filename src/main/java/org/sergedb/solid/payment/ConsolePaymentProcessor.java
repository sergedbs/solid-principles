package org.sergedb.solid.payment;

import org.sergedb.solid.model.Order;

public class ConsolePaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(Order order) {
        System.out.println("Processing payment for " + order.getId() + " - Amount: $" + String.format("%.2f", order.getTotal()));
        System.out.println("Payment successful!");
    }
}
