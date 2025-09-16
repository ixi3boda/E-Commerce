package com.example.E_Commerce.Mapper;

import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CartItemMapper {
    private CartItemMapper() {}

    public static CartItem toEntity(CartItemDTO dto) {
        CartItem cartItem = new CartItem();
        cartItem.setId(dto.getId());
        cartItem.setProduct(ProductMapper.toEntity(dto.getProductDTO()));
        cartItem.setQuantity(dto.getQuantity());
        return cartItem;
    }

    public static CartItemDTO toDTO(CartItem entity) {
        CartItemDTO cartItemDTO = new CartItemDTO();
        cartItemDTO.setId(entity.getId());
        cartItemDTO.setProductDTO(ProductMapper.toDTO(entity.getProduct()));
        cartItemDTO.setQuantity(entity.getQuantity());
        return cartItemDTO;
    }

    public static List<CartItem> toEntities(List<CartItemDTO> dtos) {
        if (dtos == null) return Collections.emptyList();
        List<CartItem> list = new ArrayList<>(dtos.size());
        for (CartItemDTO dto : dtos) list.add(toEntity(dto));
        return list;
    }

    public static List<CartItemDTO> toDTOs(List<CartItem> entities) {
        if (entities == null) return Collections.emptyList();
        List<CartItemDTO> list = new ArrayList<>(entities.size());
        for (CartItem e : entities) list.add(toDTO(e));
        return list;
    }
}
