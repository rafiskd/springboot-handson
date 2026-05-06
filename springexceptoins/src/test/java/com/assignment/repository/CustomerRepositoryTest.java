package com.assignment.repository;

import com.assignment.entity.Address;
import com.assignment.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CustomerRepositoryTest {
    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void saveAndFindCustomer() {
        Address address = new Address();
        address.setStreet("Main St");
        address.setCity("City");
        address.setZip("12345");
        Customer customer = new Customer();
        customer.setName("John");
        customer.setAddress(address);
        Customer saved = customerRepository.save(customer);
        assertNotNull(saved.getId());
        Customer found = customerRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("John", found.getName());
        assertEquals("Main St", found.getAddress().getStreet());
    }
}
