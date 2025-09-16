package com.example.E_Commerce.Mapper;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.Entity.Cart;
import lombok.AllArgsConstructor;
import lombok.Data;

public final class CartMapper {
    private CartMapper() {}

    public static Cart toEntity(CartDTO dto) {
        if (dto == null) return null;
        Cart cart = new Cart();
        cart.setId(dto.getId());
        cart.setUser(UserMapper.toEntity(dto.getUserDTO()));
        cart.setItems(CartItemMapper.toEntities(dto.getItems()));
        return cart;
    }

    public static CartDTO toDTO(Cart entity) {
        if (entity == null) return null;
        CartDTO dto = new CartDTO();
        dto.setId(entity.getId());
        dto.setItems(CartItemMapper.toDTOs(entity.getItems()));
        dto.setUserDTO(UserMapper.toDTO(entity.getUser()));
        return dto;
    }
}
