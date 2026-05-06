package com.example.assignment8.service;

import com.example.assignment8.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
    private final Map<Long, Product> productRepo = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Product> getAllProducts() {
        return new ArrayList<>(productRepo.values());
    }
    public Product getProductById(Long id) {
        return productRepo.get(id);
    }
    public Product addProduct(Product product) {
        long id = idCounter.getAndIncrement();
        product.setId(id);
        productRepo.put(id, product);
        return product;
    }
    public Product updateProduct(Long id, Product product) {
        if (!productRepo.containsKey(id)) return null;
        product.setId(id);
        productRepo.put(id, product);
        return product;
    }
    public boolean deleteProduct(Long id) {
        return productRepo.remove(id) != null;
    }
}
