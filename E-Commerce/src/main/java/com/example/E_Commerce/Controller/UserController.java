package com.example.E_Commerce.Controller;

import com.example.E_Commerce.DTO.AuthRequest;
import com.example.E_Commerce.DTO.AuthResponse;
import com.example.E_Commerce.DTO.RegisterRequest;
import com.example.E_Commerce.DTO.UserDTO;
import com.example.E_Commerce.Entity.User;
import com.example.E_Commerce.Mapper.UserMapper;
import com.example.E_Commerce.Repository.UserRepository;
import com.example.E_Commerce.Service.AuthService;
import com.example.E_Commerce.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
@AllArgsConstructor
public class UserController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final UserService userService;

    @GetMapping("/all")
    public ResponseEntity <List<UserDTO>> getAllUsers(Authentication authentication){
        String email = authentication.getName();
        return ResponseEntity.ok(userService.getAllUsers(email));
    }

    @DeleteMapping("/delete/{email}")
    public ResponseEntity <UserDTO> deleteUser(@PathVariable String email){
        return ResponseEntity.ok(userService.deleteUser(email));
    }

    @PostMapping("/promote/{email}")
    public ResponseEntity <UserDTO> promoteUser(@PathVariable String email){
        return ResponseEntity.ok(userService.promoteUser(email));
    }

    @PostMapping("/demote/{email}")
    public ResponseEntity <UserDTO> demoteUser(@PathVariable String email){
        return ResponseEntity.ok(userService.demoteUser(email));
    }

    @GetMapping("/me")
    public ResponseEntity <UserDTO> getUser(Authentication authentication){
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        UserDTO userDTO = UserMapper.toDTO(user);
        return ResponseEntity.ok(userDTO);
    }

    @GetMapping("/role")
    public ResponseEntity<String> getUserRole(Authentication authentication) {
        if (authentication == null || authentication.getAuthorities().isEmpty()) {
            return ResponseEntity.badRequest().body("No role found");
        }

        String role = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("USER");

        return ResponseEntity.ok(role);
    }



    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/update")
    public ResponseEntity<UserDTO> updateUser(
            @RequestBody UserDTO userDTO,
            Authentication authentication
    ) {
        String email = authentication.getName();
        User updatedUser = userService.updateUserByEmail(email, userDTO);
        return ResponseEntity.ok(UserMapper.toDTO(updatedUser));
    }
}
