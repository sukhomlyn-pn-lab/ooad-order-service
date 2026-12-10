package ua.edu.ucu.apps.orders.order;

/** One line of an order. */
public record Item(String name, double price) {
    public Item {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (price < 0) {
            throw new IllegalArgumentException("price must not be negative");
        }
    }
}
