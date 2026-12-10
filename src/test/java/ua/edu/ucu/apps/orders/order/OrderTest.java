package ua.edu.ucu.apps.orders.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.delivery.DhlDeliveryStrategy;
import ua.edu.ucu.apps.orders.delivery.PostDeliveryStrategy;
import ua.edu.ucu.apps.orders.payment.CreditCardPaymentStrategy;
import ua.edu.ucu.apps.orders.payment.PayPalPaymentStrategy;

class OrderTest {
    private Order order;

    @BeforeEach
    void init() {
        order = new Order();
        order.addItem(new Item("Rose", 25));
        order.addItem(new Item("Tulip", 15));
    }

    @Test
    void totalPrice() {
        assertEquals(40, order.calculateTotalPrice());
        order.removeItem(new Item("Rose", 25));
        assertEquals(15, order.calculateTotalPrice());
    }

    @Test
    void ordersGetDifferentIds() {
        assertNotEquals(order.getId(), new Order().getId());
    }

    @Test
    void processingNeedsBothStrategies() {
        assertThrows(IllegalStateException.class, () -> order.processOrder());
        order.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        assertThrows(IllegalStateException.class, () -> order.processOrder());
    }

    @Test
    void emptyOrderCannotBeProcessed() {
        Order empty = new Order();
        empty.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        empty.setDeliveryStrategy(new PostDeliveryStrategy());
        assertThrows(IllegalStateException.class, empty::processOrder);
    }

    @Test
    void successfulOrderIsPaidAndShipped() {
        PayPalPaymentStrategy payPal = new PayPalPaymentStrategy("a@b.ua");
        order.setPaymentStrategy(payPal);
        order.setDeliveryStrategy(new DhlDeliveryStrategy());
        assertTrue(order.processOrder());
        assertEquals(OrderStatus.SHIPPED, order.getStatus());
        assertEquals(40, payPal.getCharged());
        assertTrue(order.getTrackingNote().startsWith("DHL"));
    }

    @Test
    void strategiesCanBeSwappedAtRunTime() {
        order.setPaymentStrategy(new CreditCardPaymentStrategy("4111111111111111"));
        List<List<Item>> delivered = new ArrayList<>();
        Delivery spy = items -> {
            delivered.add(items);
            return "spy";
        };
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.setDeliveryStrategy(spy);
        assertTrue(order.processOrder());
        assertEquals(1, delivered.size());
        assertEquals(2, delivered.get(0).size());
        assertEquals("spy", order.getTrackingNote());
    }

    @Test
    void declinedPaymentStopsTheOrder() {
        order.setPaymentStrategy(new CreditCardPaymentStrategy("0000"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        assertFalse(order.processOrder());
        assertEquals(OrderStatus.PAYMENT_FAILED, order.getStatus());
    }

    @Test
    void observersSeeEveryStatusChangeInOrder() {
        List<OrderStatus> seen = new ArrayList<>();
        order.subscribe((o, status) -> seen.add(status));
        order.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.processOrder();
        assertEquals(List.of(OrderStatus.PAID, OrderStatus.SHIPPED), seen);
    }

    @Test
    void unsubscribedObserverIsNotCalled() {
        List<OrderStatus> seen = new ArrayList<>();
        OrderObserver observer = (o, status) -> seen.add(status);
        order.subscribe(observer);
        order.unsubscribe(observer);
        order.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.processOrder();
        assertTrue(seen.isEmpty());
    }
}
