package ua.edu.ucu.apps.orders.mail;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.orders.delivery.PostDeliveryStrategy;
import ua.edu.ucu.apps.orders.order.Item;
import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.payment.PayPalPaymentStrategy;

class MailTest {
    private final Client adult = new Client("Olena", 30, Sex.FEMALE, "olena@example.com");
    private final Client teen = new Client("Taras", 15, Sex.MALE, "taras@example.com");

    @Test
    void clientIdsAreAssignedInOrder() {
        Client a = new Client("A", 20, Sex.MALE, "a@x.ua");
        Client b = new Client("B", 20, Sex.MALE, "b@x.ua");
        assertEquals(a.getId() + 1, b.getId());
        assertTrue(a.getId() >= 0);
    }

    @Test
    void birthdayMailDependsOnTheClient() {
        Mail mail = new BirthdayMail().create(adult);
        assertEquals("olena@example.com", mail.to());
        assertTrue(mail.subject().contains("birthday"));
        assertTrue(mail.body().startsWith("Dear Ms. Olena"), mail.body());
        assertTrue(new BirthdayMail().create(teen).body().startsWith("Hi Taras"));
    }

    @Test
    void giftMailDependsOnAge() {
        assertTrue(new GiftMail().create(adult).body().contains("wine"));
        assertTrue(new GiftMail().create(teen).body().contains("chocolates"));
    }

    @Test
    void templatesPickTheStrategyByCode() {
        MailTemplates templates = new MailTemplates();
        assertTrue(templates.create(new MailInfo(adult, MailCode.BIRTHDAY)).subject().contains("birthday"));
        assertEquals("A gift for you", templates.create(new MailInfo(adult, MailCode.GIFT)).subject());
    }

    @Test
    void newKindOfLetterIsRegisteredNotHardCoded() {
        MailTemplates templates = new MailTemplates();
        assertThrows(IllegalArgumentException.class, () -> templates.create(new MailInfo(adult, MailCode.ORDER_STATUS)));
        templates.register(MailCode.ORDER_STATUS, c -> new Mail(c.getEmail(), "Status", "ok"));
        assertEquals("Status", templates.create(new MailInfo(adult, MailCode.ORDER_STATUS)).subject());
    }

    @Test
    void mailBoxSendsEverythingOnceAndEmptiesItself() {
        InMemoryMailSender sender = new InMemoryMailSender();
        MailBox box = new MailBox(new MailTemplates(), sender);
        box.addMailInfo(new MailInfo(adult, MailCode.BIRTHDAY));
        box.addMailInfo(new MailInfo(teen, MailCode.GIFT));
        assertEquals(2, box.size());
        assertEquals(2, box.sendAll());
        assertEquals(0, box.size());
        assertEquals(0, box.sendAll());
        List<Mail> sent = sender.getSent();
        assertEquals(List.of("olena@example.com", "taras@example.com"), sent.stream().map(Mail::to).toList());
    }

    @Test
    void notifierMailsEveryStatusChange() {
        InMemoryMailSender sender = new InMemoryMailSender();
        Order order = new Order();
        order.addItem(new Item("Rose", 25));
        order.setPaymentStrategy(new PayPalPaymentStrategy("olena@example.com"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.subscribe(new EmailOrderNotifier(adult, sender));
        order.processOrder();
        assertEquals(2, sender.getSent().size());
        assertTrue(sender.getSent().get(1).subject().endsWith("SHIPPED"));
    }
}
