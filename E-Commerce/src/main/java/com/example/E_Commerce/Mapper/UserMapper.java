package com.example.E_Commerce.Mapper;

import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.DTO.UserDTO;
import com.example.E_Commerce.Entity.Order;
import com.example.E_Commerce.Entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


public final class UserMapper {
    private UserMapper() {}

    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User user = new User();
        user.setId(dto.getId());
        user.setEmail(dto.getEmail());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setProfilePicUrl(dto.getProfilePicUrl());
        user.setRole(dto.getRole());
        return user;
    }

    public static UserDTO toDTO(User entity) {
        if (entity == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setEmail(entity.getEmail());
        dto.setUsername(entity.getUsername());
        dto.setPassword(entity.getPassword());
        dto.setProfilePicUrl(entity.getProfilePicUrl());
        dto.setRole(entity.getRole());
        return dto;
    }
}
