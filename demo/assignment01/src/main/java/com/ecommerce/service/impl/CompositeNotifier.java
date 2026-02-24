package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

import java.util.List;

public class CompositeNotifier implements Notifier {
    private final List<Notifier> notifiers;

    public CompositeNotifier(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    @Override
    public void onOrderConfirmed(Order order) {
        for (Notifier notifier : notifiers) {
            notifier.onOrderConfirmed(order);
        }
    }

    @Override
    public void onOrderCancelled(Order order) {
        for (Notifier notifier : notifiers) {
            notifier.onOrderCancelled(order);
        }
    }

    @Override
    public void onOrderShipped(Order order, String trackingNumber) {
        for (Notifier notifier : notifiers) {
            notifier.onOrderShipped(order, trackingNumber);
        }
    }
}
