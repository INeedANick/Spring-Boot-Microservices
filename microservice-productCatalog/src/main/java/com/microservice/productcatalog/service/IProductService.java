package com.microservice.productcatalog.service;

import com.microservice.productcatalog.dto.ProductDto;
import com.microservice.productcatalog.entities.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    List<ProductDto> findAll();
    Optional<ProductDto> findById(Long id);
    void save (Product product);
    void deleteById(Long id);
}
