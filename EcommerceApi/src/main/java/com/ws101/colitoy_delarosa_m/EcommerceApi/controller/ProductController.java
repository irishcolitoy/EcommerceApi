package com.ws101.colitoy_delarosa_m.ecommerceapi.controller;

import com.ws101.colitoy_delarosa_m.EcommerceApi.model.Product;
import com.ws101.colitoy_delarosa_m.EcommerceApi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET ALL
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // FILTER
    @GetMapping("/filter")
    public List<Product> filterProducts(
            @RequestParam String filterType,
            @RequestParam String filterValue) {

        switch (filterType.toLowerCase()) {
            case "category":
                return productService.filterByCategory(filterValue);
            case "price":
                String[] prices = filterValue.split("-");
                double min = Double.parseDouble(prices[0]);
                double max = Double.parseDouble(prices[1]);
                return productService.filterByPrice(min, max);
            case "name":
                return productService.filterByName(filterValue);
            default:
                return productService.getAllProducts();
        }
    }

    // POST - CREATE
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product newProduct = productService.createProduct(product);
        return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }

    // PUT - UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product updated = productService.updateProduct(id, productDetails);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // PATCH - PARTIAL UPDATE
    @PatchMapping("/{id}")
    public ResponseEntity<Product> partialUpdateProduct(@PathVariable Long id, @RequestBody Product partialDetails) {
        Product existing = productService.getProductById(id);
        if (existing != null) {
            if (partialDetails.getName() != null) existing.setName(partialDetails.getName());
            if (partialDetails.getDescription() != null) existing.setDescription(partialDetails.getDescription());
            if (partialDetails.getPrice() != 0) existing.setPrice(partialDetails.getPrice());
            if (partialDetails.getCategory() != null) existing.setCategory(partialDetails.getCategory());
            if (partialDetails.getQuantity() != 0) existing.setQuantity(partialDetails.getQuantity());

            productService.updateProduct(id, existing);
            return new ResponseEntity<>(existing, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productService.deleteProduct(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}