package com.example.E_Commerce.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {

    private String email;
    private String password;
    private String profilePicUrl = "https://cdn-icons-png.flaticon.com/512/149/149071.png";
}
