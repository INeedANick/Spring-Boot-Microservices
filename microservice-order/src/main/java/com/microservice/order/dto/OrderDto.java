package com.microservice.order.dto;

import com.microservice.order.entities.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {

    private String userName;
    private String shippingAddress;
    private String phoneNumber;
    private String email;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private List<CartItemDto> productList;
    private BigDecimal amount;
    private OrderStatus status = OrderStatus.PENDING;
}
