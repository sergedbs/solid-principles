package org.sergedb.solid.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String id;
    private final List<String> items;
    private double total;

    public Order(String id) {
        this.id = id;
        this.items = new ArrayList<>();
        this.total = 0.0;
    }

    public void addItem(String item) {
        items.add(item);
    }

    public String getId() {
        return id;
    }

    public List<String> getItems() {
        return new ArrayList<>(items);
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Order{id='" + id + "', items=" + items + ", total=$" + String.format("%.2f", total) + "}";
    }
}
