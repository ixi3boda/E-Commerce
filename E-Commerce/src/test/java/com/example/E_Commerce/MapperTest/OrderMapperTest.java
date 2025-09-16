package com.example.E_Commerce.MapperTest;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.DTO.UserDTO;
import com.example.E_Commerce.Entity.Cart;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.Order;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Mapper.OrderMapper;
import org.junit.jupiter.api.Test;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class OrderMapperTest {

    @Test
    void testToEntity() {
        CartItemDTO cartItemDTO = new CartItemDTO();
        cartItemDTO.setQuantity(1);

        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(10L);
        cartDTO.setItems(Collections.singletonList(cartItemDTO));

        UserDTO userDTO = new UserDTO();
        userDTO.setId(5L);
        userDTO.setEmail("test@example.com");
        userDTO.setUsername("John");

        OrderDTO dto = new OrderDTO();
        dto.setId(100L);
        dto.setUserDTO(userDTO);

        Order entity = OrderMapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(100L, entity.getId());
        assertNotNull(entity.getUser());
        assertEquals(5L, entity.getUser().getId());
        assertEquals("test@example.com", entity.getUser().getEmail());
    }

    @Test
    void testToEntity_NullInput() {
        assertNull(OrderMapper.toEntity(null));
    }

    @Test
    void testToDTO() {
        User user = new User();
        user.setId(2L);
        user.setEmail("alice@example.com");
        user.setUsername("Alice");

        CartItem item = new CartItem();
        item.setQuantity(3);
        item.setProduct(null);

        Cart cart = new Cart();
        cart.setId(20L);
        cart.setItems(Collections.singletonList(item));

        Order entity = new Order();
        entity.setId(200L);
        entity.setUser(user);

        OrderDTO dto = OrderMapper.toDTO(entity);

        assertNotNull(dto);
        assertEquals(200L, dto.getId());
        assertNotNull(dto.getUserDTO());
        assertEquals("alice@example.com", dto.getUserDTO().getEmail());
    }

    @Test
    void testToDTO_NullInput() {
        assertNull(OrderMapper.toDTO(null));
    }
}
