package com.avisoft.e_commerce_api.dto;
import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
    private String category;
}

