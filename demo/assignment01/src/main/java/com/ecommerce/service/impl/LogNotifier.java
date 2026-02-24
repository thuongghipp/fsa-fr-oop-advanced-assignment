package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class LogNotifier implements Notifier {
    @Override
    public void onOrderConfirmed(Order order) {
        System.out.println("[LOG] Order created: " + order.getId() + " for customer " + order.getCustomerId());
    }

    @Override
    public void onOrderCancelled(Order order) {
        System.out.println("[LOG] Order cancelled: " + order.getId());
    }

    @Override
    public void onOrderShipped(Order order, String trackingNumber) {
        System.out.println("[LOG] Order shipped: " + order.getId());
    }
}
