package com.example.E_Commerce.DTO;

import com.example.E_Commerce.Entity.Role;
import lombok.Data;

import java.util.List;

@Data
public class UserDTO {

    private Long id;

    private String email;

    private String username;

    private String password;

    private String profilePicUrl = "https://cdn-icons-png.flaticon.com/512/149/149071.png";

    private Role role;

    private CartDTO cartDTO;

    private List <OrderDTO> ordersDTO;
}
