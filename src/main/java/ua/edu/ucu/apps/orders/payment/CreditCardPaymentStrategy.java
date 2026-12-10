package ua.edu.ucu.apps.orders.payment;

/** TODO: accept a 16-digit card number (spaces allowed) that passes the Luhn check; count what was charged. */
public class CreditCardPaymentStrategy implements Payment {

    public CreditCardPaymentStrategy(String cardNumber) {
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
