package com.example.E_Commerce.MapperTest;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.Cart;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Mapper.CartMapper;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class CartMapperTest {

    @Test
    void testToEntity() {
        CartItemDTO itemDTO = new CartItemDTO();
        itemDTO.setQuantity(2);

        CartDTO dto = new CartDTO();
        dto.setId(100L);
        dto.setItems(Collections.singletonList(itemDTO));

        Cart entity = CartMapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(100L, entity.getId());
        assertNotNull(entity.getItems());
        assertEquals(1, entity.getItems().size());

        CartItem item = entity.getItems().get(0);
        assertEquals(2, item.getQuantity());
        assertNotNull(item.getProduct());
        assertEquals(1L, item.getProduct().getId());
    }

    @Test
    void testToEntity_NullInput() {
        assertNull(CartMapper.toEntity(null));
    }

    @Test
    void testToDTO() {
        Product product = new Product();
        product.setId(10L);
        product.setName("Laptop");
        product.setPrice(1200);

        CartItem item = new CartItem();
        item.setProduct(product);
        item.setQuantity(1);

        Cart entity = new Cart();
        entity.setId(200L);
        entity.setItems(Collections.singletonList(item));

        CartDTO dto = CartMapper.toDTO(entity);

        assertNotNull(dto);
        assertEquals(200L, dto.getId());
        assertNotNull(dto.getItems());
        assertEquals(1, dto.getItems().size());

        CartItemDTO itemDTO = dto.getItems().get(0);
        assertEquals(10L, itemDTO.getProductDTO().getId());
        assertEquals("Laptop", itemDTO.getProductDTO().getName());
        assertEquals(1200, itemDTO.getProductDTO().getPrice());
        assertEquals(1, itemDTO.getQuantity());
    }

    @Test
    void testToDTO_NullInput() {
        assertNull(CartMapper.toDTO(null));
    }
}
