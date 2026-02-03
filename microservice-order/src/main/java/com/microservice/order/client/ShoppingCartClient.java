package com.microservice.order.client;

import com.microservice.order.dto.ShoppingCartDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient( name = "msvc-shoppingCart", url = "localhost:9010/api/shopping-cart" )
public interface ShoppingCartClient {

    @GetMapping("/{id}/details")
    public ResponseEntity<ShoppingCartDto> findShoppingCartByUserId(@PathVariable Long id);
}
