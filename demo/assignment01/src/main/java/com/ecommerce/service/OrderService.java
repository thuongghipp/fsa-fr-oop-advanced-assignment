package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

import java.util.Arrays;
import java.util.List;

public class OrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final InventoryService inventoryService;
    private final PricingService pricingService;
    private final PaymentService paymentService;
    private final Notifier notifier;

    public OrderService() {
        this(
                new InMemoryProductRepository(),
                new InMemoryOrderRepository(),
                new InventoryService(),
                new PricingService(Arrays.asList(
                        new ElectronicsDiscountPolicy(),
                        new ClothingDiscountPolicy(),
                        new DefaultDiscountPolicy()
                )),
                new PaymentService(Arrays.asList(
                        new CreditCardProcessor(),
                        new PaypalProcessor(),
                        new BankTransferProcessor()
                )),
                new CompositeNotifier(Arrays.asList(
                        new EmailNotifier(),
                        new SmsNotifier(),
                        new LogNotifier(),
                        new AnalyticsNotifier()
                ))
        );
    }

    public OrderService(
            ProductRepository productRepository,
            OrderRepository orderRepository,
            InventoryService inventoryService,
            PricingService pricingService,
            PaymentService paymentService,
            Notifier notifier
    ) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.inventoryService = inventoryService;
        this.pricingService = pricingService;
        this.paymentService = paymentService;
        this.notifier = notifier;
    }

    public String createOrder(
            String customerId,
            String customerEmail,
            List<String> productIds,
            String paymentMethod,
            String shippingAddress
    ) {
        PaymentMethod method = PaymentMethod.fromText(paymentMethod);
        if (method == null) {
            System.out.println("ERROR: Unsupported payment method: " + paymentMethod);
            return null;
        }

        List<Product> reservedProducts = inventoryService.reserveProducts(productIds, productRepository);
        if (reservedProducts == null) {
            return null;
        }

        List<OrderItem> orderItems = pricingService.buildOrderItems(reservedProducts);
        double subtotal = pricingService.calculateSubtotal(orderItems);
        double total = paymentService.applyFee(method, subtotal);
        boolean paymentSuccess = paymentService.pay(method, total);

        if (!paymentSuccess) {
            System.out.println("ERROR: Payment failed!");
            inventoryService.rollbackReserved(reservedProducts);
            return null;
        }

        String orderId = "ORD-" + System.currentTimeMillis();
        Order order = new Order(
                orderId,
                customerId,
                customerEmail,
                shippingAddress,
                orderItems,
                total,
                method,
                OrderStatus.CONFIRMED
        );
        orderRepository.save(order);
        notifier.onOrderConfirmed(order);
        return orderId;
    }

    public void cancelOrder(String orderId) {
        Order order = orderRepository.findById(orderId);
        if (order == null) {
            System.out.println("ERROR: Order not found: " + orderId);
            return;
        }
        if (order.getStatus() != OrderStatus.CONFIRMED) {
            System.out.println("ERROR: Cannot cancel order in status: " + order.getStatus());
            return;
        }

        order.setStatus(OrderStatus.CANCELLED);
        inventoryService.restoreByOrder(order, productRepository);
        notifier.onOrderCancelled(order);
    }

    public void shipOrder(String orderId, String trackingNumber) {
        Order order = orderRepository.findById(orderId);
        if (order == null) {
            System.out.println("ERROR: Order not found: " + orderId);
            return;
        }
        if (order.getStatus() != OrderStatus.CONFIRMED) {
            System.out.println("ERROR: Cannot ship order in status: " + order.getStatus());
            return;
        }

        order.setStatus(OrderStatus.SHIPPED);
        notifier.onOrderShipped(order, trackingNumber);
    }

    public void printAllOrders() {
        for (Order order : orderRepository.findAll()) {
            System.out.println("Order: " + order.getId() + " - Status: " + order.getStatus() + " - Total: $" + order.getTotal());
        }
    }
}
