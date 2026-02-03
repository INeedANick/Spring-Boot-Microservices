package com.microservice.payment.repository;

import com.microservice.payment.entities.Payment;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends CrudRepository<Payment, Long> {

    List<Payment> findByUserId(Long userId);
    Optional<Payment> findByOrderId(Long orderId);
}
