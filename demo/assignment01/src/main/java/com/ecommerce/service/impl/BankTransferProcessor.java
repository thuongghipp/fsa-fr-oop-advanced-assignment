package com.ecommerce.service.impl;
import com.ecommerce.model.*;
import com.ecommerce.service.*;

public class BankTransferProcessor implements PaymentProcessor {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.BANK_TRANSFER;
    }

    @Override
    public double applyFee(double amount) {
        return amount;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Waiting for bank transfer confirmation...");
        return true;
    }
}
