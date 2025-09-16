package com.example.E_Commerce.ServiceTest;

import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.Cart;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Repository.CartRepository;
import com.example.E_Commerce.Repository.ProductRepository;
import com.example.E_Commerce.Repository.UserRepository;
import com.example.E_Commerce.Service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CartService cartService;

    private User user;
    private Product product;
    private Cart cart;

    @BeforeEach
    void setup(){
        user = new User();
        user.setId(42L);
        user.setEmail("u@example.com");

        product = new Product();
        product.setId(500L);
        product.setName("Gadget");
        product.setStockQuantity(20);

        CartItem ci = new CartItem();
        ci.setId(1L);
        ci.setProduct(product);
        ci.setQuantity(1);

        cart = new Cart();
        cart.setId(77L);
        cart.setUser(user);
        cart.setItems(new ArrayList<>(List.of(ci)));
    }

    @Test
    void getCartForUser_returnsCartDTO_whenExists() {
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.of(cart));
        var dto = cartService.getCartForUser(user);
        assertNotNull(dto);
        assertEquals(77L, dto.getId());
        assertNotNull(dto.getItems());
    }

    @Test
    void addItemToCart_createsCartAndAddsItem_whenCartMissing() {
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.empty());
        when(productRepository.findById(product.getId())).thenReturn(Optional.of(product));
        when(cartRepository.save(any(Cart.class))).thenAnswer(i -> {
            Cart c = i.getArgument(0);
            if (c.getId() == null) c.setId(900L);
            return c;
        });
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        CartItemDTO dto = new CartItemDTO();
        dto.setProductDTO(null);
        com.example.E_Commerce.DTO.ProductDTO pDto = new com.example.E_Commerce.DTO.ProductDTO();
        pDto.setId(product.getId());
        dto.setProductDTO(pDto);
        dto.setQuantity(2);

        var added = cartService.addItemToCart(dto, user);
        assertNotNull(added);
        assertEquals(product.getId(), added.getProduct().getId());
        verify(cartRepository, atLeastOnce()).save(any(Cart.class));
    }

    @Test
    void removeItemFromCart_noCart_doesNothing() {
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.empty());
        // Should not throw
        cartService.removeItemFromCart(999L, user);
        verify(cartRepository, never()).save(any(Cart.class));
    }
}
