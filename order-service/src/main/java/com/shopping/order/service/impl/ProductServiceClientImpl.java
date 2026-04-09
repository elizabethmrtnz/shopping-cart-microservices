package com.shopping.order.service.impl;



import com.shopping.common.response.ApiResponseDto;
import com.shopping.order.client.ProductClient;
import com.shopping.order.dto.ProductDto;
import com.shopping.order.service.ProductServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductServiceClientImpl implements ProductServiceClient {

    private final ProductClient feignClient;

    @Override
    public ProductDto getProduct(Long productId) {

        ApiResponseDto<ProductDto> response = feignClient.getProduct(productId);

        return response.getData();
    }
}