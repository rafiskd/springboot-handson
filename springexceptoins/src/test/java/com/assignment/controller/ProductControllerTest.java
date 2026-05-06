package com.assignment.controller;

import com.assignment.entity.Product;
import com.assignment.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductControllerTest {
    @Mock
    private ProductService productService;
    @InjectMocks
    private ProductController productController;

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
    void getProduct_success() {
        when(productService.getProduct(1L)).thenReturn(product);
        ResponseEntity<Product> response = productController.getProduct(1L);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Laptop", response.getBody().getName());
    }

    @Test
    void getAllProducts_success() {
        when(productService.getAllProducts()).thenReturn(Arrays.asList(product));
        ResponseEntity<List<Product>> response = productController.getAllProducts();
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void createProduct_success() {
        when(productService.createProduct(any(Product.class))).thenReturn(product);
        ResponseEntity<Product> response = productController.createProduct(product);
        assertEquals(201, response.getStatusCodeValue());
        assertEquals("Laptop", response.getBody().getName());
    }

    @Test
    void updateProduct_success() {
        when(productService.updateProduct(eq(1L), any(Product.class))).thenReturn(product);
        ResponseEntity<Product> response = productController.updateProduct(1L, product);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void deleteProduct_success() {
        doNothing().when(productService).deleteProduct(1L);
        ResponseEntity<Void> response = productController.deleteProduct(1L);
        assertEquals(204, response.getStatusCodeValue());
    }
}
