package com.avisoft.e_commerce_api.dto;

import lombok.Data;

@Data
public class PaymentDTO {

    private Long id;
    private Double amount;
    private String paymentDate;
    private String paymentMethod;
    private OrderSummaryDTO order;
}
