package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.auth.LoginRequest;
import com.ProyectoReservas.dto.auth.LoginResponse;
import com.ProyectoReservas.service.interfaces.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}

