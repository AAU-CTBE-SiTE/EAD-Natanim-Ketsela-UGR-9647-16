package com.site.ai_service.model;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Order {
    private Long id;
    private String customerId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
}