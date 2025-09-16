package com.example.E_Commerce.ServiceTest;

import com.example.E_Commerce.DTO.UserDTO;
import com.example.E_Commerce.Entity.Role;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Repository.CartRepository;
import com.example.E_Commerce.Repository.UserRepository;
import com.example.E_Commerce.Service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private CartRepository cartRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void findByEmail_returnsUser_whenExists() {
        User u = new User();
        u.setEmail("x@y.com");
        u.setId(7L);
        when(userRepository.findByEmail("x@y.com")).thenReturn(Optional.of(u));
        User found = userService.findByEmail("x@y.com");
        assertNotNull(found);
        assertEquals(7L, found.getId());
    }

    @Test
    void findByEmail_throws_whenNotFound() {
        when(userRepository.findByEmail("nope")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> userService.findByEmail("nope"));
    }

    @Test
    void promoteUser_changesRoleToAdmin() {
        User u = new User();
        u.setEmail("a@b.com");
        u.setRole(Role.USER);
        when(userRepository.findByEmail("a@b.com")).thenReturn(Optional.of(u));
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        UserDTO dto = userService.promoteUser("a@b.com");
        assertEquals("ADMIN", dto.getRole().name());
    }
}
