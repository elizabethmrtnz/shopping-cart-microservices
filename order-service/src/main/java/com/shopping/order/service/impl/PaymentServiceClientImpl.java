package com.shopping.order.service.impl;


import com.shopping.common.response.ApiResponseDto;
import com.shopping.order.client.PaymentClient;
import com.shopping.order.dto.PaymentRequestDto;
import com.shopping.order.dto.PaymentResponseDto;
import com.shopping.order.service.PaymentServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentServiceClientImpl implements PaymentServiceClient {

    private final PaymentClient client;

    @Override
    public PaymentResponseDto processPayment(PaymentRequestDto request) {

        ApiResponseDto<PaymentResponseDto> response = client.processPayment(request);

        return response.getData();
    }
}