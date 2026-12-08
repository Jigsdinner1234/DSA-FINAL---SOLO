package com.example.warehouse.dto;

import com.example.warehouse.model.CustomerOrder;
import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        Long id,
        LocalDate orderDate,
        int priorityLevel,
        Long customerId,
        String customerName,
        List<ItemResponse> items) {
    public record ItemResponse(Long productId, String productName, int quantity) {
    }

    public static OrderResponse from(CustomerOrder order) {
        return new OrderResponse(
                order.getId(),
                order.getOrderDate(),
                order.getPriorityLevel(),
                order.getCustomer().getId(),
                order.getCustomer().getName(),
                order.getItems().stream()
                        .map(item -> new ItemResponse(
                                item.getProduct().getId(),
                                item.getProduct().getName(),
                                item.getQuantity()))
                        .toList());
    }
}
