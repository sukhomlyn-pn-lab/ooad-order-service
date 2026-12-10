package ua.edu.ucu.apps.orders.payment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentTest {

    @Test
    void validCardPays() {
        CreditCardPaymentStrategy card = new CreditCardPaymentStrategy("4111 1111 1111 1111");
        assertTrue(card.pay(100));
        assertTrue(card.pay(50));
        assertEquals(150, card.getCharged());
    }

    @Test
    void invalidCardIsDeclined() {
        assertFalse(new CreditCardPaymentStrategy("4111 1111 1111 1112").pay(100)); // Luhn fails
        assertFalse(new CreditCardPaymentStrategy("1234").pay(100));
        assertFalse(new CreditCardPaymentStrategy(null).pay(100));
    }

    @Test
    void payPalNeedsAnEmail() {
        PayPalPaymentStrategy ok = new PayPalPaymentStrategy("olena@example.com");
        assertTrue(ok.pay(10));
        assertEquals(10, ok.getCharged());
        assertFalse(new PayPalPaymentStrategy("olena").pay(10));
    }

    @Test
    void nothingToPayIsDeclined() {
        assertFalse(new PayPalPaymentStrategy("olena@example.com").pay(0));
    }

    @Test
    void strategiesShareTheInterface() {
        Payment p = new PayPalPaymentStrategy("a@b.ua");
        assertTrue(p.pay(1));
        p = new CreditCardPaymentStrategy("4111111111111111");
        assertTrue(p.pay(1));
    }
}
