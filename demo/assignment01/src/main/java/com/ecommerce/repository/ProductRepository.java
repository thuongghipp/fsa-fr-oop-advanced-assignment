package com.ecommerce.repository;
import com.ecommerce.model.*;

public interface ProductRepository {
    Product findById(String id);
}
