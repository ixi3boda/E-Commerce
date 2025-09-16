package com.example.E_Commerce.ControllerTest;
import com.example.E_Commerce.Controller.OrderController;
import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.Entity.Order;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Service.OrderService;
import com.example.E_Commerce.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @Mock
    private UserService userService;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private OrderController orderController;

    private User user;
    private Order order;
    private OrderDTO orderDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        order = new Order();
        order.setId(100L);

        orderDTO = new OrderDTO();
        orderDTO.setId(100L);
    }




    @Test
    void testGetOrders() {
        when(authentication.getName()).thenReturn("test@example.com");
        when(userService.findByEmail("test@example.com")).thenReturn(user);
        when(orderService.getOrders(user)).thenReturn(Arrays.asList(order));

        ResponseEntity<List<OrderDTO>> response = orderController.getOrders(authentication);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals(100L, response.getBody().get(0).getId());
        verify(orderService).getOrders(user);
    }
}
