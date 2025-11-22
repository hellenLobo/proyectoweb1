package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.Role;
import com.ProyectoReservas.domain.entities.User;
import com.ProyectoReservas.domain.repositories.UserRepository;
import com.ProyectoReservas.dto.user.UserChangeStatusRequest;
import com.ProyectoReservas.dto.user.UserCreateRequest;
import com.ProyectoReservas.dto.user.UserResponse;
import com.ProyectoReservas.dto.user.UserUpdateRequest;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.UserMapper;
import com.ProyectoReservas.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(UserCreateRequest req) {

        // Email único
        if (userRepository.existsByEmailIgnoreCase(req.getEmail())) {
            throw new ConflictException("Email already in use: " + req.getEmail());
        }

        // Phone único
        if (req.getPhone() != null && !req.getPhone().isBlank()) {
            Optional<User> existingByPhone = userRepository.findByPhone(req.getPhone());
            if (existingByPhone.isPresent()) {
                throw new ConflictException("Phone already in use: " + req.getPhone());
            }
        }

        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .phone(req.getPhone())
                .role(req.getRole())
                .status(com.ProyectoReservas.domain.entities.UserStatus.ACTIVE)
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .createdAt(OffsetDateTime.now())
                .build();

        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UserUpdateRequest req) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        // Phone único
        if (req.getPhone() != null && !req.getPhone().isBlank()) {
            Optional<User> existingByPhone = userRepository.findByPhone(req.getPhone());
            if (existingByPhone.isPresent() && !existingByPhone.get().getId().equals(id)) {
                throw new ConflictException("Phone already in use: " + req.getPhone());
            }
        }

        user.setName(req.getName());
        user.setPhone(req.getPhone());
        user.setRole(req.getRole());

        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse changeStatus(Long id, UserChangeStatusRequest req) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        user.setStatus(req.getStatus());
        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse getUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public List<UserResponse> getActiveUsers() {

        return userRepository.findActiveUsers()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public List<UserResponse> getByRole(Role role) {

        return userRepository.findByRole(role)
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public List<UserResponse> search(String query) {

        return userRepository.searchUsers(query)
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }
}
