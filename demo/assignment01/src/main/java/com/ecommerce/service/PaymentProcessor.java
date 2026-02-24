package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

public interface PaymentProcessor {
    PaymentMethod method();
    double applyFee(double amount);
    boolean pay(double amount);
}
