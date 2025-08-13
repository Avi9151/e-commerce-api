package com.avisoft.e_commerce_api.dto;

import com.avisoft.e_commerce_api.entity.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDTO {
    private Long id;
    private LocalDateTime orderDate;
    private double totalAmount;
    private OrderStatus status;
    private UserDTO user;
    private List<OrderItemDTO> items;
}
