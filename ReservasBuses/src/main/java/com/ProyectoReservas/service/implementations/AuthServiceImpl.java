package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.User;
import com.ProyectoReservas.domain.entities.UserStatus;
import com.ProyectoReservas.domain.repositories.UserRepository;
import com.ProyectoReservas.dto.auth.LoginRequest;
import com.ProyectoReservas.dto.auth.LoginResponse;
import com.ProyectoReservas.exception.UnauthorizedException;
import com.ProyectoReservas.security.JwtTokenProvider;
import com.ProyectoReservas.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmailIgnoreCase(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new UnauthorizedException("User is not active");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        String token = jwtTokenProvider.generateToken(user);

        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(user.getId())
                .name(user.getName())
                .role(user.getRole())
                .build();
    }
}

