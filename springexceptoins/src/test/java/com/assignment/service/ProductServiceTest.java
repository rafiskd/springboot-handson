package com.assignment.service;

import com.assignment.entity.Product;
import com.assignment.exception.ResourceNotFoundException;
import com.assignment.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(1000.0);
    }

    @Test
    void getProduct_found() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        Product found = productService.getProduct(1L);
        assertEquals("Laptop", found.getName());
    }

    @Test
    void getProduct_notFound() {
        when(productRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> productService.getProduct(2L));
    }

    @Test
    void createProduct_success() {
        when(productRepository.save(any(Product.class))).thenReturn(product);
        Product created = productService.createProduct(product);
        assertEquals("Laptop", created.getName());
    }

    @Test
    void updateProduct_success() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        product.setName("Tablet");
        Product updated = productService.updateProduct(1L, product);
        assertEquals("Tablet", updated.getName());
    }

    @Test
    void deleteProduct_success() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        doNothing().when(productRepository).delete(product);
        assertDoesNotThrow(() -> productService.deleteProduct(1L));
    }
}
