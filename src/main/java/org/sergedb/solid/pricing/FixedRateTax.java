package org.sergedb.solid.pricing;

public class FixedRateTax implements TaxCalculator {
    private final double taxRate;

    public FixedRateTax(double taxRate) {
        this.taxRate = taxRate;
    }

    @Override
    public double calculateTax(double amount) {
        return amount * taxRate;
    }
}
