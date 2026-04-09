package com.shopping.order.client;


import com.shopping.common.response.ApiResponseDto;
import com.shopping.order.dto.PaymentRequestDto;
import com.shopping.order.dto.PaymentResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "payment-service", url = "http://localhost:8083/api/payments")
public interface PaymentClient {

    @PostMapping
    ApiResponseDto<PaymentResponseDto> processPayment(@RequestBody PaymentRequestDto request);
}