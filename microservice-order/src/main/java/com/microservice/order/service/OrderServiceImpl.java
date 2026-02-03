package com.microservice.order.service;

import com.microservice.order.client.ShoppingCartClient;
import com.microservice.order.client.UserClient;
import com.microservice.order.dto.*;
import com.microservice.order.entities.Order;
import com.microservice.order.entities.OrderStatus;
import com.microservice.order.entities.Product;
import com.microservice.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements IOrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserClient userClient;

    @Autowired
    private ShoppingCartClient shoppingCartClient;


    @Override
    public List<OrderDto> findAll() {
        List<Order> orders = (List<Order>) orderRepository.findAll();

        return orders.stream()
                .map(order -> OrderDto.builder()
                        .userName(order.getUserName())
                        .shippingAddress(order.getShippingAddress())
                        .phoneNumber(order.getPhoneNumber())
                        .email(order.getEmail())
                        .orderDate(order.getOrderDate())
                        .deliveryDate(order.getDeliveryDate())
                        .productList(order.getProductList().stream()
                                .map(product -> CartItemDto.builder()
                                        .productName(product.getName())
                                        .price(product.getPrice())
                                        .quantity(product.getQuantity())
                                        .totalPrice(
                                                product.getPrice().multiply(
                                                        BigDecimal.valueOf(product.getQuantity()))
                                        ).build()).collect(Collectors.toList()))
                        .amount(order.getAmount())
                        .status(order.getStatus())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> findOrderByUserId(Long userId) {
        List<Order> orders = orderRepository.findOrderByUserId(userId);


        return orders.stream()
                .map(order -> OrderDto.builder()
                        .userName(order.getUserName())
                        .shippingAddress(order.getShippingAddress())
                        .phoneNumber(order.getPhoneNumber())
                        .email(order.getEmail())
                        .orderDate(order.getOrderDate())
                        .deliveryDate(order.getDeliveryDate())
                        .productList(order.getProductList().stream()
                                .map(product -> CartItemDto.builder()
                                        .productName(product.getName())
                                        .price(product.getPrice())
                                        .quantity(product.getQuantity())
                                        .totalPrice(
                                                product.getPrice().multiply(
                                                        BigDecimal.valueOf(product.getQuantity()))
                                        ).build()).collect(Collectors.toList()))
                        .amount(order.getAmount())
                        .status(order.getStatus())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public Optional<OrderDto> findById(Long id) {
        return orderRepository.findById(id)
                .map(order -> OrderDto.builder()
                        .userName(order.getUserName())
                        .shippingAddress(order.getShippingAddress())
                        .phoneNumber(order.getPhoneNumber())
                        .email(order.getEmail())
                        .orderDate(order.getOrderDate())
                        .deliveryDate(order.getDeliveryDate())
                        .productList(order.getProductList().stream()
                                .map(product -> CartItemDto.builder()
                                        .productName(product.getName())
                                        .price(product.getPrice())
                                        .quantity(product.getQuantity())
                                        .totalPrice(
                                                product.getPrice().multiply(
                                                        BigDecimal.valueOf(product.getQuantity()))
                                        ).build()).collect(Collectors.toList()))
                        .amount(order.getAmount())
                        .status(order.getStatus())
                        .build()
                );
    }

    @Override
    public void save(Long userId) {

        UserDto user = userClient.findUserById(userId).getBody();
        assert user != null;

        ShoppingCartDto shoppingCartDto =
                shoppingCartClient.findShoppingCartByUserId(userId).getBody();
        assert shoppingCartDto != null;

        int days = ThreadLocalRandom.current().nextInt(3, 6);
        int hours = ThreadLocalRandom.current().nextInt(0, 24);

        Order order = Order.builder()
                .userId(userId)
                .userName(user.getName())
                .shippingAddress(user.getShippingAddress())
                .phoneNumber(user.getPhoneNumber())
                .email(user.getEmail())
                .orderDate(LocalDateTime.now())
                .deliveryDate(LocalDateTime.now().plusDays(days).plusHours(hours))
                .status(OrderStatus.PENDING)
                .build();

        List<Product> products = shoppingCartDto.getProduct().stream()
                .map(cartItemDto -> Product.builder()
                        .name(cartItemDto.getProductName())
                        .quantity(cartItemDto.getQuantity())
                        .price(cartItemDto.getPrice())
                        .totalPrice(
                                cartItemDto.getPrice()
                                        .multiply(BigDecimal.valueOf(cartItemDto.getQuantity()))
                        )
                        .order(order) // 🔑 ESTA ES LA LÍNEA CLAVE
                        .build()
                )
                .toList();

        BigDecimal total = products.stream()
                .map(Product::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setProductList(products);
        order.setAmount(total);

        orderRepository.save(order);
    }


    @Override
    public void updateStatus(Long orderId) {

        Order order = orderRepository.findById(orderId).orElseThrow();

        if (order.getStatus() == OrderStatus.PURCHASED) {
            throw new IllegalStateException(
                    "Cannot change status of a purchased order"
            );
        }

        order.setStatus(OrderStatus.PURCHASED);
        orderRepository.save(order);
    }

    @Override
    public OrderPaymentInfoDto getPaymentInfo(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow();

        return OrderPaymentInfoDto.builder()
                .userId(order.getUserId())
                .amount(order.getAmount())
                .orderStatus(order.getStatus())
                .build();
    }

}
