package com.assignment.repository;

import com.assignment.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    void saveAndFindProduct() {
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(1000.0);
        Product saved = productRepository.save(product);
        assertNotNull(saved.getId());
        Product found = productRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Laptop", found.getName());
        assertEquals(1000.0, found.getPrice());
    }
}
