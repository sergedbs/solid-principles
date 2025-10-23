package org.sergedb.solid.pricing;

public class PercentageDiscount implements DiscountStrategy {
    private final double discountPercent;

    public PercentageDiscount(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount * discountPercent;
    }
}
