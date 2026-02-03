package com.microservice.shoppingcart.client;

import com.microservice.shoppingcart.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient( name = "msvc-productCatalog", url = "localhost:9090/api/product" )
public interface ProductClient {

    @GetMapping("/{id}")
    ResponseEntity<ProductDto> findProductById(@PathVariable Long id);
}
