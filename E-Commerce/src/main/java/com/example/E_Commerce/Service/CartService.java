package com.example.E_Commerce.Service;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.CartItemDTO;
import com.example.E_Commerce.Entity.Cart;
import com.example.E_Commerce.Entity.CartItem;
import com.example.E_Commerce.Entity.Product;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Mapper.CartItemMapper;
import com.example.E_Commerce.Mapper.CartMapper;
import com.example.E_Commerce.Repository.CartRepository;
import com.example.E_Commerce.Repository.ProductRepository;
import com.example.E_Commerce.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartDTO getCartForUser(User user) {
        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
        return CartMapper.toDTO(cart);
    }

    @Transactional
    public CartItem addItemToCart(CartItemDTO dto, User user) {
        Cart cart = cartRepository.findByUserId(user.getId()).orElse(null);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cart = cartRepository.save(cart);
            user.setCart(cart);
            userRepository.save(user);
        }

        Long productId = dto.getProductDTO().getId();
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem existing = cart.getItems() == null ? null :
                cart.getItems().stream()
                        .filter(i -> i.getProduct() != null && productId.equals(i.getProduct().getId()))
                        .findFirst().orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + dto.getQuantity());
        } else {
            CartItem item = CartItemMapper.toEntity(dto);
            item.setProduct(product);
            item.setCart(cart);
            if (cart.getItems() == null) cart.setItems(new ArrayList<>());
            cart.getItems().add(item);
        }

        cart = cartRepository.save(cart);
        return cart.getItems().stream()
                .filter(i -> i.getProduct() != null && productId.equals(i.getProduct().getId()))
                .findFirst()
                .orElse(null);
    }

    @Transactional
    public void removeItemFromCart(Long productId, User user) {
        Cart cart = cartRepository.findByUserId(user.getId()).orElse(null);
        if (cart == null) return;

        CartItem toRemove = cart.getItems().stream()
                .filter(i -> i.getProduct() != null && productId.equals(i.getProduct().getId()))
                .findFirst().orElse(null);

        if (toRemove != null) {
            cart.getItems().remove(toRemove);
            cartRepository.save(cart);
        }
    }

}
