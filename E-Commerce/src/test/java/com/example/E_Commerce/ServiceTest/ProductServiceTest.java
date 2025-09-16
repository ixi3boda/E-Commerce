package com.example.E_Commerce.ServiceTest;
import com.example.E_Commerce.DTO.ProductDTO;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Repository.ProductRepository;
import com.example.E_Commerce.Service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getProductById_returnsDTO_whenFound() {
        Product p = new Product();
        p.setId(1L);
        p.setName("Thing");
        when(productRepository.findById(1L)).thenReturn(Optional.of(p));
        ProductDTO dto = productService.getProductById(1L);
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
    }

    @Test
    void getProductById_returnsNull_whenNotFound() {
        when(productRepository.findById(2L)).thenReturn(Optional.empty());
        ProductDTO dto = productService.getProductById(2L);
        assertNull(dto);
    }

    @Test
    void searchProductsByName_delegatesToRepository() {
        Product p = new Product();
        p.setId(3L);
        p.setName("FindMe");
        when(productRepository.findByNameContainingIgnoreCase("find")).thenReturn(List.of(p));
        var res = productService.searchProductsByName("find");
        assertEquals(1, res.size());
        assertEquals(3L, res.get(0).getId());
    }
}
