package ua.edu.ucu.apps.orders.payment;

/** TODO: accept any account that looks like an e-mail address; count what was charged. */
public class PayPalPaymentStrategy implements Payment {

    public PayPalPaymentStrategy(String email) {
        // TODO
    }

    @Override
    public boolean pay(double amount) {
        throw new UnsupportedOperationException("TODO");
    }

    public double getCharged() {
        throw new UnsupportedOperationException("TODO");
    }
}
