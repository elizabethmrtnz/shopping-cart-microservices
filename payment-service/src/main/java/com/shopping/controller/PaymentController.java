package com.shopping.controller;


import com.shopping.common.response.ApiResponseDto;
import com.shopping.dto.PaymentRequestDto;
import com.shopping.dto.PaymentResponseDto;
import com.shopping.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public ResponseEntity<ApiResponseDto<PaymentResponseDto>> process(
            @RequestBody PaymentRequestDto request) {

        return ResponseEntity.ok(
                ApiResponseDto.success("Payment processed", service.processPayment(request))
        );
    }
}