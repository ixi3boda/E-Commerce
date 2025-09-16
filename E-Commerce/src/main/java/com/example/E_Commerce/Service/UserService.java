package com.example.E_Commerce.Service;

import com.example.E_Commerce.DTO.CartDTO;
import com.example.E_Commerce.DTO.OrderDTO;
import com.example.E_Commerce.DTO.UserDTO;
import com.example.E_Commerce.Entity.Cart;
import com.example.E_Commerce.Entity.Order;
import com.example.E_Commerce.Entity.Role;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Mapper.CartMapper;
import com.example.E_Commerce.Mapper.OrderMapper;
import com.example.E_Commerce.Mapper.UserMapper;
import com.example.E_Commerce.Repository.CartRepository;
import com.example.E_Commerce.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;

    public List <UserDTO> getAllUsers(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        List <UserDTO> users = new ArrayList<>();
        Long id = user.getId();
        for(User userr: userRepository.findAll()){
            if(userr.getId() != id) users.add(UserMapper.toDTO(userr));
        }
        return users;
    }

    public UserDTO deleteUser(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        userRepository.delete(user);
        return UserMapper.toDTO(user);
    }

    public UserDTO promoteUser(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        user.setRole(Role.ADMIN);
        user = userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    public UserDTO demoteUser(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        user.setRole(Role.USER);
        user = userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    public User updateUser(UserDTO userDTO){
      User user =  userRepository.findById(userDTO.getId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userDTO.getId()));

      user.setUsername(userDTO.getUsername());
      user.setEmail(userDTO.getEmail());
      user.setProfilePicUrl(userDTO.getProfilePicUrl());
      return user;

    }

    public User updateUserByEmail(String email, UserDTO userDTO) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setProfilePicUrl(userDTO.getProfilePicUrl());

        return userRepository.save(user);
    }

    public CartDTO getCartForUser(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        Long userId = user.getId();
        Cart cart = null;
        for(Cart cartt: cartRepository.findAll()){
             if(cartt.getUser().getId() == userId) cart = cartt;
        }
        return CartMapper.toDTO(cart);
    }

}
