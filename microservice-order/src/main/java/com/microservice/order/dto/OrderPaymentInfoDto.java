package com.microservice.order.dto;

import com.microservice.order.entities.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderPaymentInfoDto {

    private Long userId;
    private BigDecimal amount;
    private OrderStatus orderStatus;
}