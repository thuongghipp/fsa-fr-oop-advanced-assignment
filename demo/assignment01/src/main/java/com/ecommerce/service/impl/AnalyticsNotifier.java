package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class AnalyticsNotifier implements Notifier {
    @Override
    public void onOrderConfirmed(Order order) {
        System.out.println("[ANALYTICS] New order: $" + order.getTotal() + " via " + order.getPaymentMethod());
    }

    @Override
    public void onOrderCancelled(Order order) {
        // skip
    }

    @Override
    public void onOrderShipped(Order order, String trackingNumber) {
        // skip
    }
}
