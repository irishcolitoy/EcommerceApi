package com.ws101.colitoy_delarosa_m.ecommerceapi.service;

import com.ws101.colitoy_delarosa_m.EcommerceApi.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    // 1. Use List to store products
    private List<Product> products = new ArrayList<>();

    // 2. Initialize with sample data (at least 10 products)
    public ProductService() {
        products.add(new Product(1L, "Laptop", "Gaming Laptop", 55000.00, "Electronics", 10, "url1"));
        products.add(new Product(2L, "Phone", "Smartphone", 25000.00, "Electronics", 15, "url2"));
        products.add(new Product(3L, "Shirt", "Cotton Shirt", 350.00, "Clothing", 50, "url3"));
        products.add(new Product(4L, "Shoes", "Running Shoes", 2500.00, "Footwear", 20, "url4"));
        products.add(new Product(5L, "Watch", "Analog Watch", 1500.00, "Accessories", 8, "url5"));
        products.add(new Product(6L, "Bag", "Leather Bag", 1200.00, "Accessories", 12, "url6"));
        products.add(new Product(7L, "Mouse", "Wireless Mouse", 800.00, "Electronics", 25, "url7"));
        products.add(new Product(8L, "Keyboard", "Mechanical Keyboard", 2000.00, "Electronics", 18, "url8"));
        products.add(new Product(9L, "Hat", "Baseball Cap", 250.00, "Clothing", 30, "url9"));
        products.add(new Product(10L, "Sunglasses", "UV Protection", 600.00, "Accessories", 22, "url10"));
    }

    // 3. Implement methods

    // Get all products
    public List<Product> getAllProducts() {
        return products;
    }

    // Find by ID
    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Create new product
    public Product createProduct(Product product) {
        Long newId = (long) (products.size() + 1);
        product.setId(newId);
        products.add(product);
        return product;
    }

    // Update product
    public Product updateProduct(Long id, Product productDetails) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.set(i, productDetails);
                productDetails.setId(id);
                return productDetails;
            }
        }
        return null;
    }

    // Delete product
    public boolean deleteProduct(Long id) {
        return products.removeIf(product -> product.getId().equals(id));
    }

    // Filter by category
    public List<Product> filterByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Filter by price range
    public List<Product> filterByPrice(double min, double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    // Filter by name
    public List<Product> filterByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}