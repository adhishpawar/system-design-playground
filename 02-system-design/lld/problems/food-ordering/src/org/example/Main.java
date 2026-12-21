package org.example;

public class Main {
    public static void main(String[] args) {
        MenuItem pizza = new MenuItem("Pizza", 250);
        MenuItem cola = new MenuItem("Cola", 60);

        Restaurant restaurant = new Restaurant("Pizza Place");
        restaurant.addToMenu(pizza);
        restaurant.addToMenu(cola);

        Customer customer = new Customer("Asha");
        Order order = customer.placeOrder(restaurant);
        order.addItem(pizza, 2);
        order.addItem(cola, 1);

        PaymentService console = (payer, amount) ->
                System.out.println(payer + " paid " + amount);
        order.pay(console);

        System.out.println("Paid: " + order.isPaid() + ", orders for customer: " + customer.getOrders().size());

        try {
            order.addItem(new MenuItem("Burger", 120), 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
