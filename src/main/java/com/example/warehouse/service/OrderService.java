package com.example.warehouse.service;

import com.example.warehouse.dto.CreateOrderRequest;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.model.Customer;
import com.example.warehouse.model.CustomerOrder;
import com.example.warehouse.model.OrderItem;
import com.example.warehouse.model.Product;
import com.example.warehouse.repository.CustomerOrderRepository;
import com.example.warehouse.repository.CustomerRepository;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.structures.OrderBST;
import jakarta.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final CustomerOrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderBST priorityTree = new OrderBST();
    private final Set<Long> indexedOrderIds = ConcurrentHashMap.newKeySet();

    public OrderService(
            CustomerOrderRepository orderRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    @PostConstruct
    public void rebuildPriorityTree() {
        orderRepository.findAll().forEach(this::addToPriorityTree);
    }

    @Transactional
    public CustomerOrder createOrder(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found: " + request.customerId()));

        CustomerOrder order = new CustomerOrder(LocalDate.now(), request.priorityLevel(), customer);
        for (CreateOrderRequest.ItemRequest requestedItem : request.items()) {
            Product product = productRepository.findById(requestedItem.productId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Product not found: " + requestedItem.productId()));
            product.removeStock(requestedItem.quantity());
            order.addItem(new OrderItem(product, requestedItem.quantity()));
        }
        CustomerOrder saved = orderRepository.save(order);
        addToPriorityTree(saved);
        return saved;
    }

    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CustomerOrder addExistingOrderToPriorityTree(Long id) {
        CustomerOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
        addToPriorityTree(order);
        return order;
    }

    private synchronized void addToPriorityTree(CustomerOrder order) {
        if (order.getId() == null || indexedOrderIds.add(order.getId())) {
            priorityTree.insert(order);
        }
    }

    public List<CustomerOrder> getPriorityInorder() {
        return priorityTree.inorder();
    }

    public CustomerOrder getHighestPriority() {
        return priorityTree.findHighest();
    }

    public CustomerOrder getLowestPriority() {
        return priorityTree.findLowest();
    }
}
