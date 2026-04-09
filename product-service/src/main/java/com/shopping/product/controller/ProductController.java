package com.shopping.product.controller;

import com.shopping.common.response.ApiResponseDto;
import com.shopping.product.dto.ProductResponseDto;
import com.shopping.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping("/all")
    public ResponseEntity<ApiResponseDto<List<ProductResponseDto>>> getAll() {
        return ResponseEntity.ok(
                ApiResponseDto.success("Products retrieved", service.getAllProducts())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponseDto.success("Product retrieved", service.getProductById(id))
        );
    }
}