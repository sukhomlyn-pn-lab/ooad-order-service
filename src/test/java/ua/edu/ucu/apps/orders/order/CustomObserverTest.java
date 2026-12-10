package ua.edu.ucu.apps.orders.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.orders.delivery.PostDeliveryStrategy;
import ua.edu.ucu.apps.orders.mail.Client;
import ua.edu.ucu.apps.orders.mail.EmailOrderNotifier;
import ua.edu.ucu.apps.orders.mail.InMemoryMailSender;
import ua.edu.ucu.apps.orders.mail.MailTemplate;
import ua.edu.ucu.apps.orders.mail.Sex;
import ua.edu.ucu.apps.orders.payment.CreditCardPaymentStrategy;
import ua.edu.ucu.apps.orders.payment.PayPalPaymentStrategy;

class CustomObserverTest {

    @Test
    void loggingObserverRecordsStatusTransitions() {
        List<String> sinkOutput = new ArrayList<>();
        LoggingOrderObserver logger = new LoggingOrderObserver(sinkOutput::add);
        Order order = new Order();
        order.addItem(new Item("Peony", 50));
        order.setPaymentStrategy(new PayPalPaymentStrategy("taras@example.com"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.subscribe(logger);

        assertTrue(order.processOrder());
        List<String> expected = List.of(
                "Order #" + order.getId() + " -> PAID",
                "Order #" + order.getId() + " -> SHIPPED");
        assertEquals(expected, logger.getEntries());
        assertEquals(expected, sinkOutput);
    }

    @Test
    void declinedPaymentNotifiesObserversOfFailure() {
        InMemoryMailSender sender = new InMemoryMailSender();
        Client taras = new Client("Taras", 25, Sex.MALE, "taras@example.com");
        LoggingOrderObserver logger = new LoggingOrderObserver(line -> {});
        Order order = new Order();
        order.addItem(new Item("Lily", 30));
        order.setPaymentStrategy(new CreditCardPaymentStrategy("invalid"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.subscribe(new EmailOrderNotifier(taras, sender));
        order.subscribe(logger);

        assertFalse(order.processOrder());
        assertEquals(1, sender.getSent().size());
        assertEquals("Order #" + order.getId() + ": PAYMENT_FAILED", sender.getSent().get(0).subject());
        assertTrue(sender.getSent().get(0).body().startsWith("Dear Mr. Taras,"));
        assertEquals(List.of("Order #" + order.getId() + " -> PAYMENT_FAILED"), logger.getEntries());
    }

    @Test
    void greetingFormatsMaleFemaleAndMinorClients() {
        assertEquals("Hi Taras!", MailTemplate.greeting(new Client("Taras", 17, Sex.MALE, "t@x.ua")));
        assertEquals("Dear Mr. Taras,", MailTemplate.greeting(new Client("Taras", 18, Sex.MALE, "t@x.ua")));
        assertEquals("Dear Ms. Olena,", MailTemplate.greeting(new Client("Olena", 30, Sex.FEMALE, "o@x.ua")));
    }

    @Test
    void paymentRejectsNonPositiveAmountsAndNonDigits() {
        CreditCardPaymentStrategy card = new CreditCardPaymentStrategy("4111 1111 1111 1111");
        assertFalse(card.pay(0));
        assertFalse(card.pay(-10));
        assertEquals(0, card.getCharged());
        assertFalse(new CreditCardPaymentStrategy("4111-1111-1111-1111").pay(10));
        assertFalse(new PayPalPaymentStrategy(null).pay(10));
        assertFalse(new PayPalPaymentStrategy("a@b").pay(10));
    }
}
