
package com.site.ai_service.controller;

import com.site.ai_service.model.CustomerOrdersResponse;
import com.site.ai_service.service.CustomerOrderService;
import org.springframework.web.bind.annotation.*;
import org.springframework.ai.chat.client.ChatClient;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private final CustomerOrderService customerOrderService;
    private final ChatClient chatClient;

    public AiController(
            CustomerOrderService customerOrderService,
            ChatClient.Builder chatClientBuilder) {

        this.customerOrderService = customerOrderService;
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/ask")
    public Map<String, String> askQuestion(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");

        var customers = customerOrderService.getAllCustomers();
        var orders = customerOrderService.getAllOrders();

        String data = """
            CUSTOMERS:
            %s

            ORDERS:
            %s
            """.formatted(customers, orders);

        String answer = chatClient.prompt()
                .system("""
                    You are an assistant that answers questions about customers and orders.
                    Use ONLY the customer and order data provided.
                    Do not invent customers, products, quantities, or prices.
                    If the requested information is not in the data, say so.
                    """)
                .user("""
                    Here is the available database information:

                    %s

                    User question: %s
                    """.formatted(data, question))
                .call()
                .content();

        return Map.of(
                "question", question,
                "answer", answer
        );
    }
    @GetMapping("/customer/{customerId}/orders")
    public CustomerOrdersResponse getCustomerOrders(
            @PathVariable String customerId) {

        return customerOrderService.getCustomerWithOrders(customerId);
    }
}
