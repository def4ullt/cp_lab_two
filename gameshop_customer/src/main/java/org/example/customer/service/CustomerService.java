package org.example.customer.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.example.customer.model.CustomerEntity;
import org.example.customer.repository.CustomerRepository;

import java.util.List;

@ApplicationScoped
public class CustomerService {

    @Inject
    CustomerRepository customerRepository;

    public List<CustomerEntity> getAll() {
        return customerRepository.listAll();
    }

    public CustomerEntity getById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional
    public CustomerEntity create(CustomerEntity customer) {
        customer.id = null;
        customerRepository.persist(customer);
        return customer;
    }

    @Transactional
    public CustomerEntity update(Long id, CustomerEntity updates) {
        CustomerEntity customer = customerRepository.findById(id);

        if (customer == null) {
            return null;
        }

        customer.name = updates.name;
        customer.email = updates.email;

        return customer;
    }

    @Transactional
    public boolean delete(Long id) {
        return customerRepository.deleteById(id);
    }
}
