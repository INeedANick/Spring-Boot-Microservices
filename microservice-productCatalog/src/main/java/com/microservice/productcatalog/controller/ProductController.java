package com.microservice.productcatalog.controller;

import com.microservice.productcatalog.dto.ProductDto;
import com.microservice.productcatalog.entities.Product;
import com.microservice.productcatalog.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductServiceImpl productService;

    @GetMapping("/all")
    public List<ProductDto> findAll(){
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ProductDto> findById(@PathVariable Long id){
        return productService.findById(id);
    }

    @PostMapping("/save")
    public void save(@RequestBody Product product){
        productService.save(product);
    }

    @DeleteMapping("/delete")
    public void deleteById(Long id){
        productService.deleteById(id);
    }
}
