package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.domain.entities.Role;
import com.ProyectoReservas.dto.user.UserChangeStatusRequest;
import com.ProyectoReservas.dto.user.UserCreateRequest;
import com.ProyectoReservas.dto.user.UserResponse;
import com.ProyectoReservas.dto.user.UserUpdateRequest;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserCreateRequest request);

    UserResponse updateUser(Long id, UserUpdateRequest request);

    UserResponse changeStatus(Long id, UserChangeStatusRequest request);

    UserResponse getUser(Long id);

    List<UserResponse> getAllUsers();

    List<UserResponse> getActiveUsers();

    List<UserResponse> getByRole(Role role);

    List<UserResponse> search(String query);
}

