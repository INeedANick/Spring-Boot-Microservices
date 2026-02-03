package com.microservice.shoppingcart.service;

import com.microservice.shoppingcart.dto.ShoppingCartDto;
import com.microservice.shoppingcart.entities.ShoppingCart;
import com.microservice.shoppingcart.http.response.ShoppingCartByUserResponse;

import java.util.List;
import java.util.Optional;

public interface IShoppingCartService {

    List<ShoppingCartDto> findAll();
    Optional<ShoppingCartDto> findById(Long id);
    void save (ShoppingCart shoppingCart);

    ShoppingCartByUserResponse findShoppingCartByUserId(Long id);

}
