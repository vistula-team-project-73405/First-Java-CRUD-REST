package com.adel.firstjavacrudrest;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public List<Customer> searchByName(String name) {
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                name, name);
    }

    public Customer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer create(Customer customer) {
        // Ignore an ID supplied by the client: the database assigns it.
        customer.setId(null);
        return repository.save(customer);
    }

    public Customer update(Long id, Customer submittedData) {
        Customer existing = findById(id);
        existing.setFirstName(submittedData.getFirstName());
        existing.setLastName(submittedData.getLastName());
        existing.setEmail(submittedData.getEmail());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Customer existing = findById(id);
        repository.delete(existing);
    }

    // Used by the partner's separate /statistics PR.
    public long count() {
        return repository.count();
    }
}
