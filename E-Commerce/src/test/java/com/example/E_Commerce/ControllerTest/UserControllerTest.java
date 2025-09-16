package com.example.E_Commerce.ControllerTest;

import com.example.E_Commerce.Controller.UserController;
import com.example.E_Commerce.DTO.AuthRequest;
import com.example.E_Commerce.DTO.AuthResponse;
import com.example.E_Commerce.DTO.RegisterRequest;
import com.example.E_Commerce.Service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private UserController userController;

    private RegisterRequest registerRequest;
    private AuthRequest authRequest;
    private AuthResponse authResponse;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        registerRequest = new RegisterRequest();
        registerRequest.setEmail("test@example.com");
        registerRequest.setPassword("password123");

        authRequest = new AuthRequest();
        authRequest.setEmail("test@example.com");
        authRequest.setPassword("password123");

        authResponse = new AuthResponse("fake-jwt-token");
    }

    @Test
    void testRegister() {
        when(authService.register(registerRequest)).thenReturn(authResponse);

        ResponseEntity<AuthResponse> response = userController.register(registerRequest);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("fake-jwt-token", response.getBody().getToken());
        verify(authService).register(registerRequest);
    }

    @Test
    void testLogin() {
        when(authService.login(authRequest)).thenReturn(authResponse);

        ResponseEntity<AuthResponse> response = userController.login(authRequest);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("fake-jwt-token", response.getBody().getToken());
        verify(authService).login(authRequest);
    }
}
