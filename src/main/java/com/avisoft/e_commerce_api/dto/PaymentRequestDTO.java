package com.avisoft.e_commerce_api.dto;

import com.avisoft.e_commerce_api.entity.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {

    private Long orderId;
    private PaymentMethod paymentMethod;
}
