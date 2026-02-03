package com.microservice.order.controller;

import com.microservice.order.dto.OrderDto;
import com.microservice.order.dto.OrderPaymentInfoDto;
import com.microservice.order.service.OrderServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderServiceImpl orderService;

    @GetMapping("/all")
    public List<OrderDto> findAll(){
        return orderService.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<OrderDto> findOrderByUserId(@PathVariable Long userId) {
        return orderService.findOrderByUserId(userId);
    }

    @GetMapping("/{orderId}")
    public Optional<OrderDto> findById(@PathVariable Long orderId){
        return orderService.findById(orderId);
    }

    @PostMapping("/save/{userId}")
    public void save(@PathVariable Long userId){
        orderService.save(userId);
    }

    @PutMapping("/update/{orderId}")
    public  void update(@PathVariable Long orderId) {
        orderService.updateStatus(orderId);
    }

    @GetMapping("/{orderId}/payment-info")
    public OrderPaymentInfoDto getPaymentInfo(@PathVariable Long orderId) {
        return orderService.getPaymentInfo(orderId);
    }
}
