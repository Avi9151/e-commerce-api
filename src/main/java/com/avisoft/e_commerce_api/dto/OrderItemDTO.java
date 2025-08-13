package com.avisoft.e_commerce_api.dto;
import lombok.Data;

@Data
public class OrderItemDTO {
    private Long id;
    private int quantity;
    private ProductDTO product;
}
