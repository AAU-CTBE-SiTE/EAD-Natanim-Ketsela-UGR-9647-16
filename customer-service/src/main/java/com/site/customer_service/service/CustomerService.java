
package com.site.customer_service.service;

import com.site.customer_service.model.Customer;
import com.site.customer_service.repository.CustomerRepository;

import com.site.customer_service.dto.CustomerOrdersResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;



import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final RestClient restClient;

    // Create customer
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get customer by ID
    public Optional<Customer> getCustomerById(String id) {
        return customerRepository.findById(id);
    }

    // Update customer
    public Customer updateCustomer(String id, Customer updatedCustomer) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with ID: " + id));

        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setEmail(updatedCustomer.getEmail());

        return customerRepository.save(existingCustomer);
    }

    // Delete customer
    public void deleteCustomer(String id) {
        customerRepository.deleteById(id);
    }




    public CustomerOrdersResponse getCustomerWithOrders(String customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<Map<String, Object>> orders = restClient.get()
                .uri("/api/orders/customer/{customerId}", customerId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});;

        return new CustomerOrdersResponse(customer, orders);
    }

}
