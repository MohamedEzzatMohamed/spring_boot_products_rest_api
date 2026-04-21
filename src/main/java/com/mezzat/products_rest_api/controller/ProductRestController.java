package com.mezzat.products_rest_api.controller;

import com.mezzat.products_rest_api.entity.Product;
import com.mezzat.products_rest_api.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductRestController {

    @Autowired
    ProductsRepository productsRepository;

    @GetMapping("/products/")
    public List<Product> getProducts() {
        return productsRepository.findAll();
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable("id") int requestId) {
        return productsRepository.findById(requestId).get();
    }

    @PostMapping("/products/")
    public Product createProduct(@RequestBody Product product) {
        return productsRepository.save(product);
    }

    @PutMapping("/products/")
    public Product updateProduct(@RequestBody Product product) {
        return productsRepository.save(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable("id") int requestId) {
        productsRepository.deleteById(requestId);
    }
}
