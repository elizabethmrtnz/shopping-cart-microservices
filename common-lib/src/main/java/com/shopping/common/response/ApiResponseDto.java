package com.shopping.common.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDto<T> {

    private String message;
    private T data;
    private LocalDateTime timestamp;
    private String status;

    public static <T> ApiResponseDto<T> success(String message, T data) {
        return ApiResponseDto.<T>builder()
                .message(message)
                .data(data)
                .status("SUCCESS")
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponseDto<T> error(String message) {
        return ApiResponseDto.<T>builder()
                .message(message)
                .status("ERROR")
                .timestamp(LocalDateTime.now())
                .build();
    }
}