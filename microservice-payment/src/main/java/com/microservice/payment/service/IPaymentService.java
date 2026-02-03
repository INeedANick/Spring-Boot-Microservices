package com.microservice.payment.service;

import com.microservice.payment.dto.PaymentDto;
import com.microservice.payment.dto.PaymentRequestDto;

import java.util.List;
import java.util.Optional;

public interface IPaymentService {

    List<PaymentDto> findAll();
    Optional<PaymentDto> findById(Long id);
    List<PaymentDto> findByUserId(Long userId);
    Optional<PaymentDto> findByOrderId(Long orderId);
    void save(Long orderId, PaymentRequestDto methodRequest);
    void updateToRefunded(Long id);
}
