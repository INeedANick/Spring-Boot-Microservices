package com.microservice.payment.client;

import com.microservice.payment.dto.OrderPaymentInfoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "msvc-order", url = "localhost:9020/api/order")
public interface OrderClient {

    @GetMapping("/{orderId}/payment-info")
    OrderPaymentInfoDto getPaymentInfo(@PathVariable Long orderId);

    @PutMapping("/update/{orderId}")
    void update(@PathVariable Long orderId);
}