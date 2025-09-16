package com.example.E_Commerce.ServiceTest;
import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.DTO.UserDTO;
import com.example.E_Commerce.Entity.*;
import com.example.E_Commerce.Mapper.OrderMapper;
import com.example.E_Commerce.Repository.CartRepository;
import com.example.E_Commerce.Repository.OrderRepository;
import com.example.E_Commerce.Repository.ProductRepository;
import com.example.E_Commerce.Repository.UserRepository;
import com.example.E_Commerce.Service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OrderService orderService;

    private User user;
    private Product product;
    private Cart cart;
    private CartItem cartItem;

    @BeforeEach
    void setup(){
        user = new User();
        user.setId(1L);
        user.setEmail("buyer@example.com");

        product = new Product();
        product.setId(100L);
        product.setName("Widget");
        product.setStockQuantity(10);

        cartItem = new CartItem();
        cartItem.setId(5L);
        cartItem.setProduct(product);
        cartItem.setQuantity(2);

        cart = new Cart();
        cart.setId(11L);
        cart.setUser(user);
        cart.setItems(new ArrayList<>(List.of(cartItem)));
    }

    @Test
    void placeOrder_success_reducesStockAndSavesOrder() {
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.of(cart));
        // orderRepository.save should return the order given to it (simulate)
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> {
            Order o = i.getArgument(0);
            o.setId(999L);
            return o;
        });

        Order saved = orderService.placeOrder(user);

        assertNotNull(saved);
        assertEquals(999L, saved.getId());
        // product stock reduced from 10 to 8
        assertEquals(8, product.getStockQuantity());
        verify(productRepository, atLeastOnce()).save(product);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void placeOrder_cartNotFound_throws() {
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.empty());
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(user));
        assertTrue(ex.getMessage().toLowerCase().contains("cart not found"));
    }

    @Test
    void placeOrder_emptyCart_throws() {
        cart.setItems(new ArrayList<>());
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.of(cart));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(user));
        assertTrue(ex.getMessage().toLowerCase().contains("cart is empty"));
    }

    @Test
    void placeOrder_insufficientStock_throws() {
        product.setStockQuantity(1); // less than cartItem quantity 2
        when(cartRepository.findByUserId(user.getId())).thenReturn(Optional.of(cart));
        assertThrows(IllegalStateException.class, () -> orderService.placeOrder(user));
    }

    @Test
    void cancelOrder_restoresStockAndSetsCancelled() {
        // Build an order with 1 item
        Order order = new Order();
        order.setId(200L);
        order.setStatus(OrderStatus.PENDING);
        OrderItem oi = new OrderItem();
        oi.setId(10L);
        oi.setProduct(product);
        oi.setQuantity(3);
        order.setItems(new ArrayList<>(List.of(oi)));

        when(orderRepository.findById(200L)).thenReturn(Optional.of(order));
        OrderDTO dto = new OrderDTO();
        dto.setId(200L);

        orderService.cancelOrder(dto);

        assertEquals(13, product.getStockQuantity());
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
        verify(productRepository, times(1)).save(product);
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void updateOrder_changesStatusProperly() {
        Order order = new Order();
        order.setId(300L);
        order.setStatus(OrderStatus.PENDING);

        when(orderRepository.findById(300L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArgument(0));

        Order updated = orderService.updateOrder(new OrderDTO(300L, null, null, null), "SHIPPED");
        assertEquals(OrderStatus.SHIPPED, updated.getStatus());

        updated = orderService.updateOrder(new OrderDTO(300L, null, null, null), "CANCELLED");
        assertEquals(OrderStatus.CANCELLED, updated.getStatus());
    }

    @Test
    void getAllOrders_excludesOwnOrders() {
        User other = new User();
        other.setId(2L);

        Order o1 = new Order();
        o1.setId(10L);
        o1.setUser(other);

        Order o2 = new Order();
        o2.setId(11L);
        o2.setUser(user);

        when(userRepository.findByEmail("buyer@example.com")).thenReturn(Optional.of(user));
        when(orderRepository.findAll()).thenReturn(List.of(o1, o2));

        List<OrderDTO> list = orderService.getAllOrders("buyer@example.com");
        assertEquals(1, list.size());
        assertEquals(10L, list.get(0).getId());
    }
}
