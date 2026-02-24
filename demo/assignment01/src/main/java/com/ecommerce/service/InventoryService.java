package com.ecommerce.service;
import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import com.ecommerce.repository.impl.*;
import com.ecommerce.service.impl.*;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    // reserve stock truoc khi payment
    public List<Product> reserveProducts(List<String> productIds, ProductRepository productRepository) {
        List<Product> reservedProducts = new ArrayList<>();

        for (String productId : productIds) {
            Product product = productRepository.findById(productId);
            if (product == null) {
                System.out.println("ERROR: Product not found: " + productId);
                rollbackReserved(reservedProducts);
                return null;
            }
            if (product.getStock() <= 0) {
                System.out.println("ERROR: Out of stock: " + product.getName());
                rollbackReserved(reservedProducts);
                return null;
            }

            product.decreaseStock(1);
            reservedProducts.add(product);
        }

        return reservedProducts;
    }

    public void rollbackReserved(List<Product> reservedProducts) {
        for (Product product : reservedProducts) {
            product.increaseStock(1);
        }
    }

    public void restoreByOrder(Order order, ProductRepository productRepository) {
        for (OrderItem item : order.getItems()) {
            Product product = productRepository.findById(item.getProductId());
            if (product != null) {
                product.increaseStock(1);
            }
        }
    }
}
