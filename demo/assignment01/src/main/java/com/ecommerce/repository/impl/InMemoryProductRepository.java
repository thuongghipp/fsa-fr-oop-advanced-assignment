package com.ecommerce.repository.impl;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;

import java.util.HashMap;
import java.util.Map;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<String, Product> products = new HashMap<>();

    public InMemoryProductRepository() {
        // sample data
        products.put("P001", new Product("P001", "Laptop", 999.99, 50, Category.ELECTRONICS));
        products.put("P002", new Product("P002", "T-Shirt", 29.99, 200, Category.CLOTHING));
        products.put("P003", new Product("P003", "Coffee Beans", 15.99, 100, Category.FOOD));
        products.put("P004", new Product("P004", "Headphones", 149.99, 75, Category.ELECTRONICS));
    }

    @Override
    public Product findById(String id) {
        return products.get(id);
    }
}
