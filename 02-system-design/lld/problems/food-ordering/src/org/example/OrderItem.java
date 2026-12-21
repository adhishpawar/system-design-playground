package org.example;

/**
 * Association: refers to one MenuItem (* to 1). Holds the quantity, which differs per order.
 * Package-private constructor: only Order creates it (composition).
 */
public class OrderItem {
    private final MenuItem menuItem;
    private final int quantity;

    OrderItem(MenuItem menuItem, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() { return menuItem; }

    public int getQuantity() { return quantity; }

    public double subtotal() {
        return menuItem.getPrice() * quantity;
    }
}
