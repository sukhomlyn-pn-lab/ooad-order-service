package ua.edu.ucu.apps.orders.payment;

/** Strategy: how the customer pays. Returns false if the payment is declined. */
public interface Payment {
    boolean pay(double amount);
}
