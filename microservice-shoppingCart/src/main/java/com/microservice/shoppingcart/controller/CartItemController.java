package com.microservice.shoppingcart.controller;

import com.microservice.shoppingcart.entities.CartItem;
import com.microservice.shoppingcart.service.CartItemServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart-item")
public class CartItemController {

    @Autowired
    private CartItemServiceImpl cartItemService;

    @PostMapping("/save")
    public void save(@RequestBody CartItem cartItem){
        cartItemService.save(cartItem);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        cartItemService.deleteById(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody CartItem cartItem){
        cartItemService.update(id, cartItem);
    }
}
