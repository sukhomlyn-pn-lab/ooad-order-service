package ua.edu.ucu.apps.orders.mail;

import java.util.Objects;
import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.order.OrderObserver;
import ua.edu.ucu.apps.orders.order.OrderStatus;

/** Observer that e-mails the customer about every status change ("Order #7: SHIPPED"). */
public class EmailOrderNotifier implements OrderObserver {
    private final Client client;
    private final MailSender sender;

    public EmailOrderNotifier(Client client, MailSender sender) {
        this.client = Objects.requireNonNull(client, "client");
        this.sender = Objects.requireNonNull(sender, "sender");
    }

    @Override
    public void update(Order order, OrderStatus status) {
        String subject = "Order #" + order.getId() + ": " + status;
        StringBuilder body = new StringBuilder()
                .append(MailTemplate.greeting(client))
                .append("\n\nYour order #")
                .append(order.getId())
                .append(" status is now ")
                .append(status)
                .append(".");
        if (status == OrderStatus.SHIPPED && order.getTrackingNote() != null) {
            body.append("\nTracking: ").append(order.getTrackingNote());
        }
        sender.send(new Mail(client.getEmail(), subject, body.toString()));
    }
}
