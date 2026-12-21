package org.example;

import java.util.ArrayList;
import java.util.List;

/** Association: a Customer knows its Orders (1 to *). */
public class Customer {
    private final String name;
    private final List<Order> orders = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public List<Order> getOrders() { return List.copyOf(orders); }

    public Order placeOrder(Restaurant restaurant) {
        Order order = new Order(this, restaurant);
        orders.add(order);
        return order;
    }
}
