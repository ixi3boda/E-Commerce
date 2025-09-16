package com.example.E_Commerce.Service;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.Entity.*;
import com.example.E_Commerce.Mapper.CartMapper;
import com.example.E_Commerce.Mapper.OrderMapper;
import com.example.E_Commerce.Repository.CartRepository;
import com.example.E_Commerce.Repository.OrderRepository;
import com.example.E_Commerce.Repository.ProductRepository;
import com.example.E_Commerce.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order placeOrder(User user) {
        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Cart not found for user"));
        if (cart.getItems() == null || cart.getItems().isEmpty())
            throw new IllegalArgumentException("Cart is empty");
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        for (CartItem cItem : cart.getItems()) {
            Product product = cItem.getProduct();
            if (product.getStockQuantity() < cItem.getQuantity()) {
                throw new IllegalStateException("Not enough stock for product: " + product.getName());
            }
            product.setStockQuantity(product.getStockQuantity() - cItem.getQuantity());
            productRepository.save(product);

            double finalPrice = product.getPrice() * (1 - product.getDiscount());
            OrderItem oItem = new OrderItem();
            oItem.setProduct(product);
            oItem.setQuantity(cItem.getQuantity());
            oItem.setPriceAtPurchase(finalPrice);
            oItem.setOrder(order);
            order.getItems().add(oItem);
        }
        Order savedOrder = orderRepository.save(order);
        cart.getItems().clear();
        cartRepository.save(cart);
        userRepository.save(user);
        return savedOrder;
    }

    @Transactional
    public void cancelOrder(OrderDTO orderDTO) {
        Order order = orderRepository.findById(orderDTO.getId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        for (OrderItem item : order.getItems()){
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
            productRepository.save(product);
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }


    public Order updateOrder(OrderDTO orderDTO,String status){
        Order order = orderRepository.findById(orderDTO.getId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        if(status.equals("PENDING")) order.setStatus(OrderStatus.PENDING);
        else if(status.equals("SHIPPED")) order.setStatus(OrderStatus.SHIPPED);
        else if(status.equals("DELIVERED")) order.setStatus(OrderStatus.DELIVERED);
        else if(status.equals("CANCELLED")){
            order.setStatus(OrderStatus.CANCELLED);
        }
        return orderRepository.save(order);
    }

    public List <Order> getOrders(User user){
        return user.getOrders();
    }

    public List <OrderDTO> getAllOrders(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        List <OrderDTO> orders = new ArrayList<>();
        for(Order order:orderRepository.findAll()){
            if(order.getUser().getId() != user.getId()) orders.add(OrderMapper.toDTO(order));
        }
        return orders;
    }

}
