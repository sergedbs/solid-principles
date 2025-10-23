package org.sergedb.solid.pricing;

public interface DiscountStrategy {
    double applyDiscount(double amount);
}
