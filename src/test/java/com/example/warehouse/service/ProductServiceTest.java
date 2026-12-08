package com.example.warehouse.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.example.warehouse.model.Product;
import com.example.warehouse.repository.ProductRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void manualSortOrdersProductsByPriceAndStock() {
        when(productRepository.findAll()).thenReturn(List.of(
                new Product("Mid", 10.0, 3),
                new Product("Low", 2.0, 8),
                new Product("High", 20.0, 1)));

        assertEquals(List.of("Low", "Mid", "High"),
                productService.sortProducts("price").stream().map(Product::getName).toList());
        assertEquals(List.of("High", "Mid", "Low"),
                productService.sortProducts("stock").stream().map(Product::getName).toList());
    }
}
