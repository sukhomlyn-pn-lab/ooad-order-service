package ua.edu.ucu.apps.orders.order;

/** Observer: told about every status change of an order it subscribed to. */
public interface OrderObserver {
    void update(Order order, OrderStatus status);
}
