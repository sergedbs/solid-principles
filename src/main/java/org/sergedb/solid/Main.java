package org.sergedb.solid;

import org.sergedb.solid.model.Order;
import org.sergedb.solid.payment.ConsolePaymentProcessor;
import org.sergedb.solid.payment.PaymentProcessor;
import org.sergedb.solid.pricing.*;
import org.sergedb.solid.repository.InMemoryOrderRepository;
import org.sergedb.solid.repository.OrderRepository;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOLID Principles Demo: Simple Checkout ===\n");

        // Create dependencies (DIP - depend on abstractions)
        TaxCalculator taxCalculator = new FixedRateTax(0.10); // 10% tax
        DiscountStrategy discountStrategy = new PercentageDiscount(0.15); // 15% discount
        PriceCalculator priceCalculator = new PriceCalculator(taxCalculator, discountStrategy);
        PaymentProcessor paymentProcessor = new ConsolePaymentProcessor();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        // Create and process an order
        Order order = new Order("ORD-001");
        order.addItem("Laptop");
        order.addItem("Mouse");
        order.addItem("Keyboard");

        double basePrice = 1000.0;
        System.out.println("Base price: $" + basePrice);

        // Calculate total (SRP - PriceCalculator has one job)
        double total = priceCalculator.calculateTotal(basePrice);
        order.setTotal(total);

        System.out.println("Final total after discount and tax: $" + String.format("%.2f", total));
        System.out.println();

        // Process payment (SRP - PaymentProcessor has one job)
        paymentProcessor.processPayment(order);
        System.out.println();

        // Save order (SRP - OrderRepository has one job)
        orderRepository.save(order);
        System.out.println();

        // Retrieve order
        Order retrievedOrder = orderRepository.findById("ORD-001");
        System.out.println("Retrieved: " + retrievedOrder);
    }
}