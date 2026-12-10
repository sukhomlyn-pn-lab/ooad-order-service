package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Strategy: how the items get to the customer. Returns a tracking note. */
public interface Delivery {
    String deliver(List<Item> items);
}
