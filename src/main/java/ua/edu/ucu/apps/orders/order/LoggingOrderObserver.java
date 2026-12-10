package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/** Custom observer that logs every order status change. */
public class LoggingOrderObserver implements OrderObserver {
    private final Consumer<String> sink;
    private final List<String> entries = new ArrayList<>();

    public LoggingOrderObserver() {
        this(System.out::println);
    }

    public LoggingOrderObserver(Consumer<String> sink) {
        this.sink = Objects.requireNonNull(sink, "sink");
    }

    @Override
    public void update(Order order, OrderStatus status) {
        String entry = "Order #" + order.getId() + " -> " + status;
        entries.add(entry);
        sink.accept(entry);
    }

    public List<String> getEntries() {
        return List.copyOf(entries);
    }
}
