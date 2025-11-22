package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.User;
import com.ProyectoReservas.dto.user.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);
}

