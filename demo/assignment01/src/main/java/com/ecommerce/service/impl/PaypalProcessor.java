package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class PaypalProcessor implements PaymentProcessor {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.PAYPAL;
    }

    @Override
    public double applyFee(double amount) {
        return amount * 1.025;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Redirecting to PayPal...");
        return Math.random() > 0.05;
    }
}
