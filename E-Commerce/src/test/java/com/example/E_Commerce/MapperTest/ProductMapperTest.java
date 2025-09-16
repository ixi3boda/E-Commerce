package com.example.E_Commerce.MapperTest;

import com.example.E_Commerce.DTO.ProductDTO;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Mapper.ProductMapper;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ProductMapperTest {

    @Test
    void testToEntity() {
        ProductDTO dto = new ProductDTO();
        dto.setId(1L);
        dto.setName("Laptop");
        dto.setDescription("Gaming Laptop");
        dto.setPrice(1500);
        dto.setStockQuantity(10);
        dto.setDiscount(0.1);
        dto.setDeliveryDays(5);

        Product product = ProductMapper.toEntity(dto);

        assertNotNull(product);
        assertEquals(1L, product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals("Gaming Laptop", product.getDescription());
        assertEquals(1500, product.getPrice());
        assertEquals(10, product.getStockQuantity());
        assertEquals(0.1, product.getDiscount());
        assertEquals(5, product.getDeliveryDays());
    }

    @Test
    void testToDTO() {
        Product product = new Product();
        product.setId(2L);
        product.setName("Phone");
        product.setDescription("Flagship Phone");
        product.setPrice(999);
        product.setStockQuantity(20);
        product.setDiscount(0.15);
        product.setDeliveryDays(3);

        ProductDTO dto = ProductMapper.toDTO(product);

        assertNotNull(dto);
        assertEquals(2L, dto.getId());
        assertEquals("Phone", dto.getName());
        assertEquals("Flagship Phone", dto.getDescription());
        assertEquals(999, dto.getPrice());
        assertEquals(20, dto.getStockQuantity());
        assertEquals(0.15, dto.getDiscount());
        assertEquals(3, dto.getDeliveryDays());
    }

    @Test
    void testRoundTrip() {
        ProductDTO dto = new ProductDTO();
        dto.setId(5L);
        dto.setName("Tablet");
        dto.setDescription("Lightweight tablet");
        dto.setPrice(500);
        dto.setStockQuantity(8);
        dto.setDiscount(0.05);
        dto.setDeliveryDays(7);

        Product product = ProductMapper.toEntity(dto);
        ProductDTO mappedBack = ProductMapper.toDTO(product);

        assertNotNull(mappedBack);
        assertEquals(dto.getId(), mappedBack.getId());
        assertEquals(dto.getName(), mappedBack.getName());
        assertEquals(dto.getDescription(), mappedBack.getDescription());
        assertEquals(dto.getPrice(), mappedBack.getPrice());
        assertEquals(dto.getStockQuantity(), mappedBack.getStockQuantity());
        assertEquals(dto.getDiscount(), mappedBack.getDiscount());
        assertEquals(dto.getDeliveryDays(), mappedBack.getDeliveryDays());
    }
}
