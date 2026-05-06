package com.assignment.controller;

import com.assignment.entity.Address;
import com.assignment.entity.Customer;
import com.assignment.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerControllerTest {
    @Mock
    private CustomerService customerService;
    @InjectMocks
    private CustomerController customerController;

    private Customer customer;
    private Address address;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        address = new Address();
        address.setId(1L);
        address.setStreet("Main St");
        address.setCity("City");
        address.setZip("12345");
        customer = new Customer();
        customer.setId(1L);
        customer.setName("John");
        customer.setAddress(address);
    }

    @Test
    void getCustomer_success() {
        when(customerService.getCustomer(1L)).thenReturn(customer);
        ResponseEntity<Customer> response = customerController.getCustomer(1L);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("John", response.getBody().getName());
    }

    @Test
    void getAllCustomers_success() {
        when(customerService.getAllCustomers()).thenReturn(Arrays.asList(customer));
        ResponseEntity<List<Customer>> response = customerController.getAllCustomers();
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void createCustomer_success() {
        when(customerService.createCustomer(any(Customer.class))).thenReturn(customer);
        ResponseEntity<Customer> response = customerController.createCustomer(customer);
        assertEquals(201, response.getStatusCodeValue());
        assertEquals("John", response.getBody().getName());
    }

    @Test
    void updateCustomer_success() {
        when(customerService.updateCustomer(eq(1L), any(Customer.class))).thenReturn(customer);
        ResponseEntity<Customer> response = customerController.updateCustomer(1L, customer);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void deleteCustomer_success() {
        doNothing().when(customerService).deleteCustomer(1L);
        ResponseEntity<Void> response = customerController.deleteCustomer(1L);
        assertEquals(204, response.getStatusCodeValue());
    }
}
