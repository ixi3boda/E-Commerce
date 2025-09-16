package com.example.E_Commerce.ControllerTest;
import com.example.E_Commerce.Controller.CartController;
import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Repository.UserRepository;
import com.example.E_Commerce.Service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class CartControllerTest {

    @Mock
    private CartService cartService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private CartController cartController;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        when(authentication.getName()).thenReturn("test@example.com");
        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(user));
    }

    @Test
    void testGetCart() {
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(10L);

        when(cartService.getCartForUser(user)).thenReturn(cartDTO);

        ResponseEntity<CartDTO> response = cartController.getCart(authentication);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(10L, response.getBody().getId());
    }


}
