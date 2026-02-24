package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

import java.util.ArrayList;
import java.util.List;

public class PricingService {
    private final List<DiscountPolicy> discountPolicies;

    public PricingService(List<DiscountPolicy> discountPolicies) {
        this.discountPolicies = discountPolicies;
    }

    public List<OrderItem> buildOrderItems(List<Product> products) {
        List<OrderItem> items = new ArrayList<>();
        for (Product product : products) {
            double finalPrice = applyDiscount(product);
            items.add(new OrderItem(product.getId(), product.getName(), finalPrice));
        }
        return items;
    }

    public double calculateSubtotal(List<OrderItem> items) {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getFinalPrice();
        }
        return total;
    }

    private double applyDiscount(Product product) {
        for (DiscountPolicy policy : discountPolicies) {
            if (policy.supports(product)) {
                return policy.apply(product);
            }
        }
        return product.getPrice();
    }
}
