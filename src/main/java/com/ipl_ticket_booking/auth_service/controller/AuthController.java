package com.ipl_ticket_booking.auth_service.controller;

import com.ipl_ticket_booking.auth_service.dto.AuthResponse;
import com.ipl_ticket_booking.auth_service.dto.LoginRequest;
import com.ipl_ticket_booking.auth_service.dto.RegisterRequest;
import com.ipl_ticket_booking.auth_service.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/health")
    public String health() {
        return "Auth Service Working";
    }
}