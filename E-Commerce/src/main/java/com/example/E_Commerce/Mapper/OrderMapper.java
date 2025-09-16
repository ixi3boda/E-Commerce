package com.example.E_Commerce.Mapper;

import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.Entity.Order;

public final class OrderMapper {
    private OrderMapper() {}


    public static Order toEntity(OrderDTO dto) {
        if (dto == null) return null;
        Order order = new Order();
        order.setId(dto.getId());
        order.setUser(UserMapper.toEntity(dto.getUserDTO()));
        order.setItems(OrderItemMapper.toEntities(dto.getItems()));
        order.setStatus(dto.getStatus());
        return order;
    }


    public static OrderDTO toDTO(Order entity) {
        if (entity == null) return null;
        OrderDTO dto = new OrderDTO();
        dto.setId(entity.getId());
        dto.setItems(OrderItemMapper.toDTOs(entity.getItems()));
        dto.setUserDTO(UserMapper.toDTO(entity.getUser()));
        dto.setStatus(entity.getStatus());
        return dto;
    }
}
