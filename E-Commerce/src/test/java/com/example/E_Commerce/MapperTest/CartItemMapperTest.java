package com.example.E_Commerce.MapperTest;

import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Mapper.CartItemMapper;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class CartItemMapperTest {

    @Test
    void testToEntity() {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(1L);
        dto.setQuantity(3);

        CartItem entity = CartItemMapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(3, entity.getQuantity());
        assertNotNull(entity.getProduct());
        assertEquals(1L, entity.getProduct().getId());
    }

    @Test
    void testToEntity_NullInput() {
        assertNull(CartItemMapper.toEntity(null));
    }

    @Test
    void testToDTO() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(1200);

        CartItem entity = new CartItem();
        entity.setQuantity(2);
        entity.setProduct(product);

        CartItemDTO dto = CartItemMapper.toDTO(entity);

        assertNotNull(dto);
        assertEquals(1L, dto.getProductDTO().getId());
        assertEquals("Laptop", dto.getProductDTO().getName());
        assertEquals(1200, dto.getProductDTO().getPrice());
        assertEquals(2, dto.getQuantity());
    }

    @Test
    void testToDTO_NullInput() {
        assertNull(CartItemMapper.toDTO(null));
    }

    @Test
    void testToEntities() {
        CartItemDTO dto1 = new CartItemDTO();
        dto1.setQuantity(1);

        CartItemDTO dto2 = new CartItemDTO();
        dto2.setQuantity(5);

        List<CartItem> entities = CartItemMapper.toEntities(Arrays.asList(dto1, dto2));

        assertEquals(2, entities.size());
        assertEquals(10L, entities.get(0).getProduct().getId());
        assertEquals(5, entities.get(1).getQuantity());
    }

    @Test
    void testToEntities_NullInput() {
        List<CartItem> result = CartItemMapper.toEntities(null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testToDTOs() {
        Product p1 = new Product();
        p1.setId(100L);
        p1.setName("Phone");
        p1.setPrice(500);

        CartItem item1 = new CartItem();
        item1.setProduct(p1);
        item1.setQuantity(2);

        List<CartItemDTO> dtos = CartItemMapper.toDTOs(Collections.singletonList(item1));

        assertEquals(1, dtos.size());
        assertEquals(100L, dtos.get(0).getProductDTO().getId());
        assertEquals("Phone", dtos.get(0).getProductDTO().getName());
        assertEquals(2, dtos.get(0).getQuantity());
    }

    @Test
    void testToDTOs_NullInput() {
        List<CartItemDTO> result = CartItemMapper.toDTOs(null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
