package com.ecommerce.repository;
import com.ecommerce.model.*;

import java.util.List;

public interface OrderRepository {
    void save(Order order);
    Order findById(String id);
    List<Order> findAll();
}
