package com.example.demo.controller;

import com.example.demo.model.ProductRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody ProductRequest request) {
        // For now, just log and return success
        System.out.println("Product received: " + request.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body("Product created");
    }

    @GetMapping
    public ResponseEntity<String> getAllProducts() {
        // Placeholder response
        return ResponseEntity.ok("Returning all products");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable String id, @RequestBody ProductRequest request) {
        System.out.println("Updating product with ID: " + id);
        return ResponseEntity.ok("Product updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable String id) {
        System.out.println("Deleting product with ID: " + id);
        return ResponseEntity.ok("Product deleted");
    }
}