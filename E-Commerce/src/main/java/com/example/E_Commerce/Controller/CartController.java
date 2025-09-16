package com.example.E_Commerce.Controller;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.Cart;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Mapper.CartItemMapper;
import com.example.E_Commerce.Mapper.CartMapper;
import com.example.E_Commerce.Repository.UserRepository;
import com.example.E_Commerce.Service.CartService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@AllArgsConstructor
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;

    private User getUserFromAuth(Authentication authentication) {
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    @GetMapping
    public ResponseEntity<CartDTO> getCart(Authentication authentication) {
        User user = getUserFromAuth(authentication);
        return ResponseEntity.ok(cartService.getCartForUser(user));
    }

    @PostMapping("/add")
    public ResponseEntity<CartItemDTO> addItemToCart(Authentication authentication,@RequestBody CartItemDTO cartItemDTO) {
        User user = getUserFromAuth(authentication);
        CartItem cartItem = cartService.addItemToCart(cartItemDTO,user);
        return ResponseEntity.ok(CartItemMapper.toDTO(cartItem));
    }

    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<String> removeItemFromCart(Authentication authentication, @PathVariable Long productId) {
        User user = getUserFromAuth(authentication);
        cartService.removeItemFromCart(productId, user);
        return ResponseEntity.ok("Item removed successfully");
    }




}


