package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class DefaultDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean supports(Product product) {
        return true;
    }

    @Override
    public double apply(Product product) {
        return product.getPrice();
    }
}
