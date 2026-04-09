package com.shopping.order.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDto {

    @NotNull
    private Long customerId;

    @NotNull
    private List<OrderItemRequestDto> items;
}