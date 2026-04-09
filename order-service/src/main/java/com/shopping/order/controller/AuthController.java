package com.shopping.order.controller;

import com.shopping.common.response.ApiResponseDto;
import com.shopping.order.security.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ApiResponseDto<String> login(@RequestParam String username) {

        String token = jwtService.generateToken(username);

        return ApiResponseDto.success("Token generated", token);
    }
}