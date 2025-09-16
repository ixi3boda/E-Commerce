package com.example.E_Commerce.Mapper;

import com.example.E_Commerce.DTO.OrderItemDTO;
import com.example.E_Commerce.Entity.OrderItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OrderItemMapper {

    private OrderItemMapper() {}


    public static OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null) return null;
        OrderItem e = new OrderItem();
        e.setId(dto.getId());
        e.setProduct(ProductMapper.toEntity(dto.getProductDTO()));
        e.setQuantity(dto.getQuantity());
        e.setPriceAtPurchase(dto.getPriceAtPurchase());
        return e;
    }


    public static OrderItemDTO toDTO(OrderItem entity) {
        if (entity == null) return null;
        OrderItemDTO dto = new OrderItemDTO();
        dto.setId(entity.getId());
        dto.setProductDTO(ProductMapper.toDTO(entity.getProduct()));
        dto.setQuantity(entity.getQuantity());
        dto.setPriceAtPurchase(entity.getPriceAtPurchase());
        return dto;
    }


    public static List<OrderItem> toEntities(List<OrderItemDTO> dtos) {
        if (dtos == null) return Collections.emptyList();
        List<OrderItem> list = new ArrayList<>(dtos.size());
        for (OrderItemDTO d : dtos) list.add(toEntity(d));
        return list;
    }


    public static List<OrderItemDTO> toDTOs(List<OrderItem> entities) {
        if (entities == null) return Collections.emptyList();
        List<OrderItemDTO> list = new ArrayList<>(entities.size());
        for (OrderItem e : entities) list.add(toDTO(e));
        return list;
    }
}
