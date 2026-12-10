package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers items via DHL and returns a tracking note starting with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        int count = items == null ? 0 : items.size();
        return "DHL: delivering " + count + " item(s)";
    }
}
