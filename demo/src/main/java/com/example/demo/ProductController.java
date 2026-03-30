package com.example.demo;
import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
@RestController
@RequestMapping("/api/products")
public class ProductController{
    private final ProductService service;
    public ProductController (ProductService service){
        this.service=service;
    }
    @GetMapping
    public List <Product> getAllProducts(){
        return service.getAllProducts();
    }
    @PostMapping
    public Product creaProduct(@RequestBody @NonNull Product product){
        return service.createProduct(product);
    }
    @GetMapping("/{id}")
    public Product geProductById(@PathVariable @NonNull Long id){
        return service.getProductById(id);
    }
}
