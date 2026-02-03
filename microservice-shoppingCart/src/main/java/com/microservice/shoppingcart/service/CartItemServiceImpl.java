package com.microservice.shoppingcart.service;

import com.microservice.shoppingcart.repository.CartItemRepository;
import com.microservice.shoppingcart.entities.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartItemServiceImpl implements ICartItemService{

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public void save(CartItem cartItem) {
        cartItemRepository.save(cartItem);
    }

    @Override
    public void deleteById(Long id) {
        cartItemRepository.deleteById(id);
    }

    @Override
    public void update(Long id,CartItem cartItem) {
        CartItem existing = cartItemRepository.findById(id).orElseThrow();
        existing.setQuantity(cartItem.getQuantity());
        cartItemRepository.save(existing);
    }
}
