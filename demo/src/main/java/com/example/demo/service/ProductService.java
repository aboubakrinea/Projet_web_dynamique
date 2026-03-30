package com.example.demo.service;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;

import com.example.demo.repository.ProductRepository;

import java.util.List;
@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository){
        this.repository=repository;
    }
    public List<Product> getAllProducts(){
        return repository.findAll();
    }
    public Product createProduct(@NonNull Product product){
        return repository.save(product);
    }
    public Product getProductById(@NonNull Long id){
        return repository.findById(id).orElse(null);
    }
}
