package com.example.E_Commerce.Controller;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.Entity.Order;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Mapper.OrderMapper;
import com.example.E_Commerce.Service.OrderService;
import com.example.E_Commerce.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/order")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    @PostMapping("/place")
    public ResponseEntity<OrderDTO> placeOrder(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        Order order = orderService.placeOrder(user);
        return ResponseEntity.ok(OrderMapper.toDTO(order));
    }

    @DeleteMapping("/cancel")
    public ResponseEntity<String> cancelOrder(@RequestBody OrderDTO orderDTO) {
        orderService.cancelOrder(orderDTO);
        return ResponseEntity.ok("Order cancelled and stock restored.");
    }


    @GetMapping
    public ResponseEntity <List <OrderDTO>> getOrders(Authentication authentication){
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        List <Order> orders = orderService.getOrders(user);
        List <OrderDTO> ans = new ArrayList<>();
        for(Order order:orders){
            ans.add(OrderMapper.toDTO(order));
        }
        return ResponseEntity.ok(ans);
    }

    @GetMapping("/all")
    public ResponseEntity <List <OrderDTO>> getAllOrders(Authentication authentication){
        String email = authentication.getName();
        return ResponseEntity.ok(orderService.getAllOrders(email));
    }

    @PostMapping("/update")
    public ResponseEntity <OrderDTO> updateOrderStatus(@RequestBody OrderDTO orderDTO,@RequestParam String status){
       Order order = orderService.updateOrder(orderDTO,status);
       return ResponseEntity.ok(OrderMapper.toDTO(order));
    }


}
