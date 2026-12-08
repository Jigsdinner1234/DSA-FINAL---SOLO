package com.example.warehouse.controller;

import com.example.warehouse.dto.CreateOrderRequest;
import com.example.warehouse.dto.OrderResponse;
import com.example.warehouse.model.CustomerOrder;
import com.example.warehouse.service.OrderService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        OrderResponse order = OrderResponse.from(orderService.createOrder(request));
        return ResponseEntity.created(URI.create("/orders/" + order.id())).body(order);
    }

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders().stream().map(OrderResponse::from).toList();
    }

    @PostMapping("/add-to-priority-tree")
    public OrderResponse addToPriorityTree(@RequestParam Long orderId) {
        return OrderResponse.from(orderService.addExistingOrderToPriorityTree(orderId));
    }

    @GetMapping("/priority/inorder")
    public List<OrderResponse> getPriorityInorder() {
        return orderService.getPriorityInorder().stream().map(OrderResponse::from).toList();
    }

    @GetMapping("/priority/highest")
    public ResponseEntity<OrderResponse> getHighestPriority() {
        CustomerOrder order = orderService.getHighestPriority();
        return order == null ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(OrderResponse.from(order));
    }

    @GetMapping("/priority/lowest")
    public ResponseEntity<OrderResponse> getLowestPriority() {
        CustomerOrder order = orderService.getLowestPriority();
        return order == null ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(OrderResponse.from(order));
    }
}
