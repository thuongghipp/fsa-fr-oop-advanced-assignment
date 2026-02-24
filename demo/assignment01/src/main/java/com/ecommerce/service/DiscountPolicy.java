package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

public interface DiscountPolicy {
    boolean supports(Product product);
    double apply(Product product);
}
