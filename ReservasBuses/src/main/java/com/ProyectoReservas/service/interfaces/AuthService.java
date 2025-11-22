package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.auth.LoginRequest;
import com.ProyectoReservas.dto.auth.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}

