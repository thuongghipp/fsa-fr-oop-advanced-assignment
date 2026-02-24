package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class EmailNotifier implements Notifier {
    @Override
    public void onOrderConfirmed(Order order) {
        System.out.println("Sending email to " + order.getCustomerEmail() + "...");
        System.out.println("Subject: Order Confirmed - " + order.getId());
        System.out.println("Body: Your order total is $" + String.format("%.2f", order.getTotal()));
    }

    @Override
    public void onOrderCancelled(Order order) {
        System.out.println("[EMAIL] Your order " + order.getId() + " has been cancelled.");
    }

    @Override
    public void onOrderShipped(Order order, String trackingNumber) {
        System.out.println("[EMAIL] Your order " + order.getId() + " has been shipped!");
        System.out.println("Tracking: " + trackingNumber);
    }
}
