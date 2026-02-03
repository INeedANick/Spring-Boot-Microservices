package com.microservice.shoppingcart.service;

import com.microservice.shoppingcart.entities.CartItem;

public interface ICartItemService {

    void save(CartItem cartItem);
    void deleteById(Long id);
    void update(Long id, CartItem cartItem);

}
