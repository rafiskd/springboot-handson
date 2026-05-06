package com.assignment.service;

import com.assignment.entity.Address;
import com.assignment.entity.Customer;
import com.assignment.exception.ResourceNotFoundException;
import com.assignment.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceTest {
    @Mock
    private CustomerRepository customerRepository;
    @InjectMocks
    private CustomerService customerService;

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
    void getCustomer_found() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        Customer found = customerService.getCustomer(1L);
        assertEquals("John", found.getName());
        assertEquals("Main St", found.getAddress().getStreet());
    }

    @Test
    void getCustomer_notFound() {
        when(customerRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> customerService.getCustomer(2L));
    }

    @Test
    void createCustomer_success() {
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);
        Customer created = customerService.createCustomer(customer);
        assertEquals("John", created.getName());
    }

    @Test
    void updateCustomer_success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);
        customer.setName("Jane");
        Customer updated = customerService.updateCustomer(1L, customer);
        assertEquals("Jane", updated.getName());
    }

    @Test
    void deleteCustomer_success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        doNothing().when(customerRepository).delete(customer);
        assertDoesNotThrow(() -> customerService.deleteCustomer(1L));
    }
}
