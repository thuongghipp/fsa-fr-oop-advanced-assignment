package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentService {
    private final Map<PaymentMethod, PaymentProcessor> processors = new HashMap<>();

    public PaymentService(List<PaymentProcessor> paymentProcessors) {
        for (PaymentProcessor processor : paymentProcessors) {
            processors.put(processor.method(), processor);
        }
    }

    public double applyFee(PaymentMethod method, double amount) {
        PaymentProcessor processor = processors.get(method);
        if (processor == null) {
            throw new IllegalArgumentException("Unsupported payment method: " + method);
        }
        return processor.applyFee(amount);
    }

    public boolean pay(PaymentMethod method, double amount) {
        PaymentProcessor processor = processors.get(method);
        if (processor == null) {
            return false;
        }
        return processor.pay(amount);
    }
}
