package com.avisoft.e_commerce_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderSummaryDTO {

    private Long id;
    private String orderDate;
    private Double totalAmount;
    private String status;
    private UserSummaryDTO user;
    private List<OrderItemDTO> items;
}
