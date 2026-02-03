package com.microservice.shoppingcart.service;

import com.microservice.shoppingcart.client.ProductClient;
import com.microservice.shoppingcart.client.UserClient;
import com.microservice.shoppingcart.dto.ProductDto;
import com.microservice.shoppingcart.dto.UserDto;
import com.microservice.shoppingcart.http.response.ProductByCartItemResponse;
import com.microservice.shoppingcart.http.response.ShoppingCartByUserResponse;
import com.microservice.shoppingcart.repository.CartItemRepository;
import com.microservice.shoppingcart.repository.ShoppingCartRepository;
import com.microservice.shoppingcart.dto.CartItemDto;
import com.microservice.shoppingcart.dto.ShoppingCartDto;
import com.microservice.shoppingcart.entities.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ShoppingCartServiceImpl implements IShoppingCartService{

    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserClient userClient;

    @Autowired
    private ProductClient productClient;

    @Override
    public List<ShoppingCartDto> findAll() {
        return ((List<ShoppingCart>) shoppingCartRepository.findAll())
                .stream()
                .map(cart -> {
                    List<CartItemDto> items = cartItemRepository
                            .findByCartId(cart.getId())
                            .stream()
                            .map(item -> new CartItemDto(
                                    item.getProductId(),
                                    item.getQuantity()
                            ))
                            .toList();
                    return new ShoppingCartDto(
                            cart.getUserId(),
                            items
                    );
                })
                .toList();
    }

    @Override
    public Optional<ShoppingCartDto> findById(Long id) {
        return shoppingCartRepository.findById(id)
                .map(cart -> {
                    List<CartItemDto> items = cartItemRepository
                            .findByCartId(cart.getId())
                            .stream()
                            .map(item -> new CartItemDto(
                                    item.getProductId(),
                                    item.getQuantity()
                            ))
                            .toList();
                    return new ShoppingCartDto(
                            cart.getUserId(),
                            items
                    );
                });
    }

    @Override
    public void save(ShoppingCart shoppingCart) {
        shoppingCartRepository.save(shoppingCart);

    }

    @Override
    public ShoppingCartByUserResponse findShoppingCartByUserId(Long id) {

        UserDto userDto = userClient.findUserById(id).getBody();
        if (userDto == null) {
            throw new RuntimeException("User not found");
        }

        ShoppingCart shoppingCart = shoppingCartRepository.findShoppingCartByUserId(userDto.getId())
                .orElseThrow(() -> new RuntimeException("ShoppingCart not found"));

        List<CartItemDto> cartItemDtoList = shoppingCart.getItems()
                .stream()
                .map(item -> CartItemDto.builder()
                        .productId(item.getProductId())
                        .quantity(item.getQuantity())
                        .build())
                .toList();

        List<ProductByCartItemResponse> products = cartItemDtoList.stream()
                .map(item -> {

                    ProductDto product = productClient.findProductById(item.getProductId()).getBody();
                    if (product == null) {
                        throw new RuntimeException("Product not found for ID: " + item.getProductId());
                    }

                    return ProductByCartItemResponse.builder()
                            .productName(product.getName())
                            .quantity(item.getQuantity())
                            .price(product.getPrice())
                            .totalPrice(
                                    product.getPrice().multiply(
                                            BigDecimal.valueOf(item.getQuantity())
                                    )
                            )
                            .build();
                })
                .toList();


        return ShoppingCartByUserResponse.builder()
                .userId(shoppingCart.getUserId())
                .userName(userDto.getName() + " " + userDto.getLastname())
                .product(products)
                .build();
    }


}
