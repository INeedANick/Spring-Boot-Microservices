package com.microservice.payment.controller;

import com.microservice.payment.dto.PaymentDto;
import com.microservice.payment.dto.PaymentRequestDto;
import com.microservice.payment.service.PaymentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentServiceImpl paymentService;

    @GetMapping("/all")
    public List<PaymentDto> findAll(){
        return paymentService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<PaymentDto> findById(@PathVariable Long id){
        return paymentService.findById(id);
    }

    @GetMapping("/user/{userId}")
    public List<PaymentDto> findByUserId(@PathVariable Long userId){
        return paymentService.findByUserId(userId);
    }

    @GetMapping("/order/{orderId}")
    public Optional<PaymentDto> findByOrderId(@PathVariable Long orderId){
        return paymentService.findByOrderId(orderId);
    }

    @PostMapping("/order/{orderId}")
    public ResponseEntity<Void> createPayment(@PathVariable Long orderId, @RequestBody PaymentRequestDto request){
        paymentService.save(orderId, request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/refund")
    public ResponseEntity<Void> refundPayment(@PathVariable Long id) {
        paymentService.updateToRefunded(id);
        return ResponseEntity.ok().build();
    }
}







