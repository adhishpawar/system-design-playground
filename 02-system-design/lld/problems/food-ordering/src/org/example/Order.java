package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final Customer customer;      // association, * to 1
    private final Restaurant restaurant;  // association, * to 1
    // Composition: Order creates and owns its items (1 to 1..*)
    private final List<OrderItem> items = new ArrayList<>();
    private boolean paid;

    Order(Customer customer, Restaurant restaurant) {
        this.customer = customer;
        this.restaurant = restaurant;
    }

    public void addItem(MenuItem menuItem, int quantity) {
        if (!restaurant.serves(menuItem)) {
            throw new IllegalArgumentException(menuItem.getName() + " is not on " + restaurant.getName() + "'s menu");
        }
        items.add(new OrderItem(menuItem, quantity)); // created inside: composition
    }

    public double total() {
        return items.stream().mapToDouble(OrderItem::subtotal).sum();
    }

    /** Dependency: PaymentService is only a parameter, never stored. */
    public void pay(PaymentService paymentService) {
        if (items.isEmpty()) throw new IllegalStateException("Order has no items");
        paymentService.charge(customer.getName(), total());
        paid = true;
    }

    public Customer getCustomer() { return customer; }

    public Restaurant getRestaurant() { return restaurant; }

    public List<OrderItem> getItems() { return List.copyOf(items); }

    public boolean isPaid() { return paid; }
}
