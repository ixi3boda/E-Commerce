package com.example.E_Commerce.DTO;

import com.example.E_Commerce.Entity.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {

    private Long id;
    private UserDTO userDTO;
    private List<OrderItemDTO> items;
    private OrderStatus status;
}
