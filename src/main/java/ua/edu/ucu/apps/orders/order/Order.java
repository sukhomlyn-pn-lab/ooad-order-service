package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

/**
 * Context for two strategies (payment, delivery) and the subject for observers.
 */
public class Order {
    private static final AtomicLong NEXT_ID = new AtomicLong(1);

    private final long id;
    private final List<Item> items = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private Payment payment;
    private Delivery delivery;
    private OrderStatus status = OrderStatus.NEW;
    private String trackingNote;

    public Order() {
        this.id = NEXT_ID.getAndIncrement();
    }

    public long getId() {
        return id;
    }

    public void addItem(Item item) {
        items.add(Objects.requireNonNull(item, "item"));
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public void setPaymentStrategy(Payment payment) {
        this.payment = payment;
    }

    public void setDeliveryStrategy(Delivery delivery) {
        this.delivery = delivery;
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (Item item : items) {
            total += item.price();
        }
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getTrackingNote() {
        return trackingNote;
    }

    public void subscribe(OrderObserver observer) {
        Objects.requireNonNull(observer, "observer");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    /** Pays, then delivers, notifying observers of each status. Returns false if the payment is declined. */
    public boolean processOrder() {
        if (items.isEmpty() || payment == null || delivery == null) {
            throw new IllegalStateException("Order must have items, a payment strategy, and a delivery strategy");
        }
        double total = calculateTotalPrice();
        if (!payment.pay(total)) {
            setStatus(OrderStatus.PAYMENT_FAILED);
            return false;
        }
        setStatus(OrderStatus.PAID);
        trackingNote = delivery.deliver(getItems());
        setStatus(OrderStatus.SHIPPED);
        return true;
    }

    private void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        for (OrderObserver observer : List.copyOf(observers)) {
            observer.update(this, newStatus);
        }
    }
}
