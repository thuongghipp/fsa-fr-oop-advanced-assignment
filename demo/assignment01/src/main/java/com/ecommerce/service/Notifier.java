package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

public interface Notifier {
    void onOrderConfirmed(Order order);
    void onOrderCancelled(Order order);
    void onOrderShipped(Order order, String trackingNumber);
}
