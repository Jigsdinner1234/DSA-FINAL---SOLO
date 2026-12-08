package com.example.warehouse.service;

import com.example.warehouse.dto.CreateProductRequest;
import com.example.warehouse.model.Product;
import com.example.warehouse.repository.ProductRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Transactional
    public Product createProduct(CreateProductRequest request) {
        return productRepository.save(new Product(request.name(), request.price(), request.stock()));
    }

    public List<Product> sortProducts(String by) {
        List<Product> products = new ArrayList<>(productRepository.findAll());
        if ("price".equalsIgnoreCase(by)) {
            insertionSort(products, true);
        } else if ("stock".equalsIgnoreCase(by)) {
            insertionSort(products, false);
        } else {
            throw new IllegalArgumentException("Sort field must be 'price' or 'stock'");
        }
        return products;
    }

    private void insertionSort(List<Product> products, boolean byPrice) {
        for (int i = 1; i < products.size(); i++) {
            Product current = products.get(i);
            int j = i - 1;
            while (j >= 0 && comesAfter(products.get(j), current, byPrice)) {
                products.set(j + 1, products.get(j));
                j--;
            }
            products.set(j + 1, current);
        }
    }

    private boolean comesAfter(Product left, Product right, boolean byPrice) {
        return byPrice ? left.getPrice() > right.getPrice() : left.getStock() > right.getStock();
    }
}
