package com.tcs.users.mappers;

import org.springframework.stereotype.Component;

import com.tcs.users.dto.response.UserResponseDTO;
import com.tcs.users.entities.UserEntity;

@Component
public class UserMapper {
    public UserResponseDTO toDTO(UserEntity user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());
        dto.setActive(user.isActive());
        return dto;
    }
}
