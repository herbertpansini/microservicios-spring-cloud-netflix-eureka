package com.andres.springcloud.msvc.products.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.andres.springcloud.msvc.products.entities.Product;
import com.andres.springcloud.msvc.products.services.ProductService;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(this.productService.findAll());
    }
 
    @GetMapping("{id}")
    public ResponseEntity<?> details(@PathVariable long id) {
        Optional<Product> productOptional = this.productService.findById(id);
        if (productOptional.isPresent()) {
            return ResponseEntity.ok(productOptional.get());    
        }
        return ResponseEntity.notFound().build();
    }
}