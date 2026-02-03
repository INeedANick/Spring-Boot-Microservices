package com.microservice.shoppingcart.controller;

import com.microservice.shoppingcart.dto.ShoppingCartDto;
import com.microservice.shoppingcart.entities.ShoppingCart;
import com.microservice.shoppingcart.http.response.ShoppingCartByUserResponse;
import com.microservice.shoppingcart.service.ShoppingCartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/shopping-cart")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartServiceImpl shoppingCartService;

    @GetMapping("/all")
    public List<ShoppingCartDto> findAll(){
        return shoppingCartService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ShoppingCartDto> findById(@PathVariable Long id){
        return shoppingCartService.findById(id);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ShoppingCartByUserResponse> findShoppingCartByUserId(@PathVariable Long id) {
        try {
            ShoppingCartByUserResponse response = shoppingCartService.findShoppingCartByUserId(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/save")
    public void save(@RequestBody ShoppingCart shoppingCart){
        shoppingCartService.save(shoppingCart);
    }

}
