package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class SmsNotifier implements Notifier {
    @Override
    public void onOrderConfirmed(Order order) {
        // skip
    }

    @Override
    public void onOrderCancelled(Order order) {
        // skip
    }

    @Override
    public void onOrderShipped(Order order, String trackingNumber) {
        System.out.println("[SMS] Order shipped: " + trackingNumber);
    }
}
