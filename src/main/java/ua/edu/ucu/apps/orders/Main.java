package ua.edu.ucu.apps.orders;

import ua.edu.ucu.apps.orders.delivery.DhlDeliveryStrategy;
import ua.edu.ucu.apps.orders.mail.Client;
import ua.edu.ucu.apps.orders.mail.EmailOrderNotifier;
import ua.edu.ucu.apps.orders.mail.MailBox;
import ua.edu.ucu.apps.orders.mail.MailCode;
import ua.edu.ucu.apps.orders.mail.MailInfo;
import ua.edu.ucu.apps.orders.mail.MailSender;
import ua.edu.ucu.apps.orders.mail.MailTemplates;
import ua.edu.ucu.apps.orders.mail.Sex;
import ua.edu.ucu.apps.orders.mail.SmtpMailSender;
import ua.edu.ucu.apps.orders.order.Item;
import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.payment.CreditCardPaymentStrategy;

/** Demo: `docker compose up`, then open http://localhost:8025 to read the letters in Mailpit. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        MailSender sender = SmtpMailSender.fromEnvironment();
        Client olena = new Client("Olena", 21, Sex.FEMALE, "olena@example.com");
        Client taras = new Client("Taras", 16, Sex.MALE, "taras@example.com");

        Order order = new Order();
        order.addItem(new Item("11 red roses", 275));
        order.addItem(new Item("Ribbon", 40));
        order.setPaymentStrategy(new CreditCardPaymentStrategy("4111 1111 1111 1111"));
        order.setDeliveryStrategy(new DhlDeliveryStrategy());
        order.subscribe(new EmailOrderNotifier(olena, sender));
        System.out.println("Order processed: " + order.processOrder() + ", " + order.getTrackingNote());

        MailBox box = new MailBox(new MailTemplates(), sender);
        box.addMailInfo(new MailInfo(olena, MailCode.BIRTHDAY));
        box.addMailInfo(new MailInfo(taras, MailCode.GIFT));
        System.out.println("Letters sent: " + box.sendAll());
    }
}
