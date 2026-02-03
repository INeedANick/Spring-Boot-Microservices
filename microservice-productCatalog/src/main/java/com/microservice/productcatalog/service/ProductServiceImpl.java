package com.microservice.productcatalog.service;

import com.microservice.productcatalog.dto.ProductDto;
import com.microservice.productcatalog.entities.Product;
import com.microservice.productcatalog.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements IProductService{

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDto> findAll() {
        return ((List<Product>) productRepository.findAll())
                .stream()
                .map(product -> new ProductDto(
                        product.getName(),
                        product.getPrice(),
                        product.getStock()
                )).toList();
    }

    @Override
    public Optional<ProductDto> findById(Long id) {
        return productRepository.findById(id).map(product -> new ProductDto(
                product.getName(),
                product.getPrice(),
                product.getStock()
        ));
    }

    @Override
    public void save(Product product) {
        productRepository.save(product);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
