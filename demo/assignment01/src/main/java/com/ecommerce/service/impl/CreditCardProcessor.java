package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public double applyFee(double amount) {
        return amount * 1.03;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Processing credit card payment...");
        return Math.random() > 0.1;
    }
}
