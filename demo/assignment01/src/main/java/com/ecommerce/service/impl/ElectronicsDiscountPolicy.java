package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class ElectronicsDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean supports(Product product) {
        return product.getCategory() == Category.ELECTRONICS && product.getPrice() > 500;
    }

    @Override
    public double apply(Product product) {
        return product.getPrice() * 0.95;
    }
}
