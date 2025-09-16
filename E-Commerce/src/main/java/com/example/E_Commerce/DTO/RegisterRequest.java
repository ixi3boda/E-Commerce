package com.example.E_Commerce.DTO;

import com.example.E_Commerce.Entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private String email;
    private String password;
    private String username;
    private Role role;
    private String profilePicUrl = "https://cdn-icons-png.flaticon.com/512/149/149071.png";
}
