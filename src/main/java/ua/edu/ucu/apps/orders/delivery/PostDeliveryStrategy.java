package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers items via Ukrposhta and returns a tracking note starting with "Ukrposhta". */
public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        int count = items == null ? 0 : items.size();
        return "Ukrposhta: delivering " + count + " item(s)";
    }
}
