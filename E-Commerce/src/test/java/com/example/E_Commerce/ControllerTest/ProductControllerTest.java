package com.example.E_Commerce.ControllerTest;
import com.example.E_Commerce.Controller.ProductController;
import com.example.E_Commerce.DTO.ProductDTO;
import com.example.E_Commerce.Repository.ProductRepository;
import com.example.E_Commerce.Service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class ProductControllerTest {
    @Mock
    private ProductService productService;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductController productController;

    private ProductDTO productDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        productDTO = new ProductDTO(
                1L,
                "Test Product",
                "A product description",
                99.99,
                10,
                0.1,
                3,
                "https://cdn-icons-png.flaticon.com/512/149/149071.png"
        );
    }

    @Test
    void testCreateProduct() {
        when(productService.createProduct(productDTO)).thenReturn(productDTO);

        ResponseEntity<ProductDTO> response = productController.createProduct(productDTO);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Test Product", response.getBody().getName());
        verify(productService).createProduct(productDTO);
    }

    @Test
    void testGetAllProducts() {
        when(productService.getAllProducts()).thenReturn(Arrays.asList(productDTO));

        ResponseEntity<List<ProductDTO>> response = productController.getAllProducts();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals("Test Product", response.getBody().get(0).getName());
        verify(productService).getAllProducts();
    }

    @Test
    void testGetProductById() {
        when(productService.getProductById(1L)).thenReturn(productDTO);

        ResponseEntity<ProductDTO> response = productController.getProduct(1L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1L, response.getBody().getId());
        verify(productService).getProductById(1L);
    }

    @Test
    void testUpdateProduct() {
        when(productService.updateProduct(1L, productDTO)).thenReturn(productDTO);

        ResponseEntity<ProductDTO> response = productController.updateProduct(1L, productDTO);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Test Product", response.getBody().getName());
        verify(productService).updateProduct(1L, productDTO);
    }

    @Test
    void testDeleteProduct() {
        doNothing().when(productService).deleteProduct(1L);

        ResponseEntity<Void> response = productController.deleteProduct(1L);

        assertEquals(204, response.getStatusCodeValue());
        verify(productService).deleteProduct(1L);
    }
}
