package com.example.productmanagement;

import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = List.of(
            new Product(1, "Bàn phím cơ", 1500000.0),
            new Product(2, "Chuột không dây", 850000.0),
            new Product(3, "Màn hình 24 inch", 3200000.0)
    );

    public List<Product> getAllProducts() {
        return products;
    }
}
