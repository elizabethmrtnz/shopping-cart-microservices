package com.shopping.order.controller;


import com.shopping.common.response.ApiResponseDto;
import com.shopping.order.dto.OrderRequestDto;
import com.shopping.order.dto.OrderResponseDto;
import com.shopping.order.security.JwtService;
import com.shopping.order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }


    @PostMapping("/create")
    public ResponseEntity<ApiResponseDto<OrderResponseDto>> create(
            @RequestBody @Valid OrderRequestDto request) {

        return ResponseEntity.ok(
                ApiResponseDto.success("Order created", service.createOrder(request))
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<OrderResponseDto>> get(@PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponseDto.success("Order retrieved", service.getOrder(id))
        );
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<ApiResponseDto<OrderResponseDto>> pay(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponseDto.success("Order paid", service.payOrder(id))
        );
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponseDto<OrderResponseDto>> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponseDto.success("Order cancelled", service.cancelOrder(id))
        );
    }
}