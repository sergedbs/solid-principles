package org.sergedb.solid.pricing;

public class PriceCalculator {
    private final TaxCalculator taxCalculator;
    private final DiscountStrategy discountStrategy;

    public PriceCalculator(TaxCalculator taxCalculator, DiscountStrategy discountStrategy) {
        this.taxCalculator = taxCalculator;
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double basePrice) {
        double discount = discountStrategy.applyDiscount(basePrice);
        double priceAfterDiscount = basePrice - discount;
        double tax = taxCalculator.calculateTax(priceAfterDiscount);
        return priceAfterDiscount + tax;
    }
}
