package com.example.warehouse.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.List;

public record CreateOrderRequest(
        @NotNull Long customerId,
        @Min(1) @Max(10) int priorityLevel,
        @NotEmpty List<@Valid ItemRequest> items) {
    public record ItemRequest(@NotNull Long productId, @Positive int quantity) {
    }
}
