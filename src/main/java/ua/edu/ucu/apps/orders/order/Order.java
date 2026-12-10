package ua.edu.ucu.apps.orders.order;

import java.util.List;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

/**
 * Context for two strategies (payment, delivery) and the subject for observers.
 * TODO: implement. See the class diagram in the README and OrderTest.
 */
public class Order {

    public long getId() {
        throw new UnsupportedOperationException("TODO");
    }

    public void addItem(Item item) {
        throw new UnsupportedOperationException("TODO");
    }

    public void removeItem(Item item) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Item> getItems() {
        throw new UnsupportedOperationException("TODO");
    }

    public void setPaymentStrategy(Payment payment) {
        throw new UnsupportedOperationException("TODO");
    }

    public void setDeliveryStrategy(Delivery delivery) {
        throw new UnsupportedOperationException("TODO");
    }

    public double calculateTotalPrice() {
        throw new UnsupportedOperationException("TODO");
    }

    public OrderStatus getStatus() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getTrackingNote() {
        throw new UnsupportedOperationException("TODO");
    }

    public void subscribe(OrderObserver observer) {
        throw new UnsupportedOperationException("TODO");
    }

    public void unsubscribe(OrderObserver observer) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Pays, then delivers, notifying observers of each status. Returns false if the payment is declined. */
    public boolean processOrder() {
        throw new UnsupportedOperationException("TODO");
    }
}
