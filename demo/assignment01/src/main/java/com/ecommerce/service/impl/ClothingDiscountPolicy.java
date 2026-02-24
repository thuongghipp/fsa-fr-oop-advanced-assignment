package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class ClothingDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean supports(Product product) {
        return product.getCategory() == Category.CLOTHING;
    }

    @Override
    public double apply(Product product) {
        return product.getPrice() * 0.90;
    }
}
