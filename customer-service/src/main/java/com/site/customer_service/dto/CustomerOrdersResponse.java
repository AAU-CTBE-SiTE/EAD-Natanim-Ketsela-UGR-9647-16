
package com.site.customer_service.dto;

import com.site.customer_service.model.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOrdersResponse {

    private Customer customer;

    private List<Map<String, Object>> orders;
}
