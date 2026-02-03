package com.microservice.payment.service;

import com.microservice.payment.client.OrderClient;
import com.microservice.payment.dto.OrderPaymentInfoDto;
import com.microservice.payment.dto.OrderStatus;
import com.microservice.payment.dto.PaymentDto;
import com.microservice.payment.dto.PaymentRequestDto;
import com.microservice.payment.entities.Payment;
import com.microservice.payment.entities.PaymentStatus;
import com.microservice.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements IPaymentService{

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderClient orderClient;


    @Override
    public List<PaymentDto> findAll() {
        List<Payment> paymentList = (List<Payment>) paymentRepository.findAll();

        return paymentList.stream()
                .map(payment -> PaymentDto.builder()
                        .userId(payment.getUserId())
                        .orderId(payment.getOrderId())
                        .amount(payment.getAmount())
                        .status(payment.getStatus())
                        .paymentMethod(payment.getPaymentMethod())
                        .createdAt(payment.getCreatedAt())
                        .build()
                ).toList();
    }

    @Override
    public Optional<PaymentDto> findById(Long id) {
        return paymentRepository.findById(id).map(payment -> PaymentDto.builder()
                .userId(payment.getUserId())
                .orderId(payment.getOrderId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod())
                .createdAt(payment.getCreatedAt())
                .build());
    }

    @Override
    public List<PaymentDto> findByUserId(Long userId) {
        List<Payment> paymentList = (List<Payment>) paymentRepository.findByUserId(userId);

        return paymentList.stream()
                .map(payment -> PaymentDto.builder()
                        .orderId(payment.getOrderId())
                        .amount(payment.getAmount())
                        .status(payment.getStatus())
                        .paymentMethod(payment.getPaymentMethod())
                        .createdAt(payment.getCreatedAt())
                        .build()
                ).toList();
    }

    @Override
    public Optional<PaymentDto> findByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId).map(payment -> PaymentDto.builder()
                .userId(payment.getUserId())
                .orderId(payment.getOrderId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod())
                .createdAt(payment.getCreatedAt())
                .build());
    }

    @Override
    public void save(Long orderId, PaymentRequestDto request) {

        OrderPaymentInfoDto orderInfo = orderClient.getPaymentInfo(orderId);

        if (orderInfo.getOrderStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Order is not payable");
        }

        boolean isValidPayment =
                request.getPaymentMethod() != null &&
                        request.getAmount().compareTo(orderInfo.getAmount()) == 0;

        Payment payment = Payment.builder()
                .orderId(orderId)
                .userId(orderInfo.getUserId())
                .amount(orderInfo.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .status(isValidPayment ? PaymentStatus.PAID : PaymentStatus.FAILED)
                .createdAt(LocalDateTime.now())
                .build();

        if (payment.getStatus() == PaymentStatus.PAID) {
            orderClient.update(orderId);
        }

        paymentRepository.save(payment);
    }

    @Override
    public void updateToRefunded(Long id) {

    }
}
