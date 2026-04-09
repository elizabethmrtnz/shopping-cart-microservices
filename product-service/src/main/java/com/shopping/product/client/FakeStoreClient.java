package com.shopping.product.client;


import com.shopping.product.dto.ProductResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "fakeStoreClient", url = "https://fakestoreapi.com")
public interface FakeStoreClient {

    @GetMapping("/products")
    List<ProductResponseDto> getAllProducts();

    @GetMapping("/products/{id}")
    ProductResponseDto getProduct(@PathVariable Long id);
}