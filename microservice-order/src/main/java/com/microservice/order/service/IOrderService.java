package com.microservice.order.service;

import com.microservice.order.dto.OrderDto;
import com.microservice.order.dto.OrderPaymentInfoDto;
import com.microservice.order.entities.Order;
import com.microservice.order.entities.OrderStatus;

import java.util.List;
import java.util.Optional;

public interface IOrderService {

    List<OrderDto> findAll();
    List<OrderDto> findOrderByUserId(Long userId);
    Optional<OrderDto> findById(Long id);
    void save(Long userId);
    void updateStatus(Long orderId);
    OrderPaymentInfoDto getPaymentInfo(Long orderId);
}
