package com.sliit.product_service.controller;


import com.sliit.product_service.model.Product;
import com.sliit.product_service.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository){
        this.productRepository =productRepository;
    }

    @PostMapping
    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    @GetMapping
    public List<Product> getllProducts(){
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public Product getProductById(long id){
        return productRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteProductById(Long id){
        productRepository.deleteById(id);
    }


}
