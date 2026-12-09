
package com.site.ai_service.service;

import com.site.ai_service.model.Customer;
import com.site.ai_service.model.CustomerOrdersResponse;
import com.site.ai_service.model.Order;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class CustomerOrderService {

    private final RestClient restClient;

    public CustomerOrderService(
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {

        this.restClient = builder.build();
    }

    public Customer getCustomer(String customerId) {

        return restClient.get()
                .uri("http://CUSTOMER-SERVICE/api/customers/{id}", customerId)
                .retrieve()
                .body(Customer.class);
    }

    public List<Order> getCustomerOrders(String customerId) {

        return restClient.get()
                .uri("http://ORDERS-SERVICE/api/orders/customer/{customerId}",
                        customerId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Order>>() {});
    }
    public CustomerOrdersResponse getCustomerWithOrders(String customerId) {

        Customer customer = getCustomer(customerId);

        List<Order> orders = getCustomerOrders(customerId);

        return new CustomerOrdersResponse(customer, orders);
    }
    public List<Customer> getAllCustomers() {
        return restClient.get()
                .uri("http://CUSTOMER-SERVICE/api/customers")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Customer>>() {});
    }

    public List<Order> getAllOrders() {
        return restClient.get()
                .uri("http://ORDERS-SERVICE/api/orders")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Order>>() {});
    }
}
