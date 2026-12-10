package ua.edu.ucu.apps.orders.mail;

import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.order.OrderObserver;
import ua.edu.ucu.apps.orders.order.OrderStatus;

/** Observer that e-mails the customer about every status change ("Order #7: SHIPPED"). TODO: implement. */
public class EmailOrderNotifier implements OrderObserver {

    public EmailOrderNotifier(Client client, MailSender sender) {
        // TODO
    }

    @Override
    public void update(Order order, OrderStatus status) {
        throw new UnsupportedOperationException("TODO");
    }
}
