package com.shopping.order.client;


import com.shopping.common.response.ApiResponseDto;
import com.shopping.order.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "product-service", url = "http://localhost:8081/api/products")
public interface ProductClient {

    @GetMapping("/{id}")
    ApiResponseDto<ProductDto> getProduct(@PathVariable Long id);
}
