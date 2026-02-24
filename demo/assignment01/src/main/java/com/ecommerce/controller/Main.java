package com.ecommerce.controller;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.*;
import com.ecommerce.service.impl.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductRepository productRepository = new InMemoryProductRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();
        InventoryService inventoryService = new InventoryService();

        PricingService pricingService = new PricingService(Arrays.asList(
                new ElectronicsDiscountPolicy(),
                new ClothingDiscountPolicy(),
                new DefaultDiscountPolicy()
        ));

        PaymentService paymentService = new PaymentService(Arrays.asList(
                new CreditCardProcessor(),
                new PaypalProcessor(),
                new BankTransferProcessor()
        ));

        Notifier notifier = new CompositeNotifier(List.of(
                new EmailNotifier(),
                new SmsNotifier(),
                new LogNotifier(),
                new AnalyticsNotifier()
        ));

        OrderService service = new OrderService(
                productRepository,
                orderRepository,
                inventoryService,
                pricingService,
                paymentService,
                notifier
        );
        
        String orderId = service.createOrder(
            "CUST-001",
            "john@example.com",
            Arrays.asList("P001", "P002"),
            "CREDIT_CARD",
            "123 Main St, City"
        );
        
        if (orderId != null) {
            System.out.println("\n=== Order Created: " + orderId + " ===\n");
            service.shipOrder(orderId, "TRACK-12345");
        }
        
        System.out.println("\n=== All Orders ===");
        service.printAllOrders();
    }
}
