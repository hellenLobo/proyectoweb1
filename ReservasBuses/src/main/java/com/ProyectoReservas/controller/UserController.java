package com.ProyectoReservas.controller;

import com.ProyectoReservas.domain.entities.Role;
import com.ProyectoReservas.dto.user.UserChangeStatusRequest;
import com.ProyectoReservas.dto.user.UserCreateRequest;
import com.ProyectoReservas.dto.user.UserResponse;
import com.ProyectoReservas.dto.user.UserUpdateRequest;
import com.ProyectoReservas.service.interfaces.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse create(@Valid @RequestBody UserCreateRequest request) {
        return userService.createUser(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request
    ) {
        return userService.updateUser(id, request);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse changeStatus(
            @PathVariable Long id,
            @Valid @RequestBody UserChangeStatusRequest request
    ) {
        return userService.changeStatus(id, request);
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public UserResponse get(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public List<UserResponse> getActive() {
        return userService.getActiveUsers();
    }

    @GetMapping("/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getByRole(@PathVariable Role role) {
        return userService.getByRole(role);
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> search(@RequestParam("q") String query) {
        return userService.search(query);
    }
}
