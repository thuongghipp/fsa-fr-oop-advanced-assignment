package com.ecommerce.model;

import java.util.List;

public class Order {
    private final String id;
    private final String customerId;
    private final String customerEmail;
    private final String shippingAddress;
    private final List<OrderItem> items;
    private final double total;
    private final PaymentMethod paymentMethod;
    private OrderStatus status;

    public Order(
            String id,
            String customerId,
            String customerEmail,
            String shippingAddress,
            List<OrderItem> items,
            double total,
            PaymentMethod paymentMethod,
            OrderStatus status
    ) {
        this.id = id;
        this.customerId = customerId;
        this.customerEmail = customerEmail;
        this.shippingAddress = shippingAddress;
        this.items = items;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
