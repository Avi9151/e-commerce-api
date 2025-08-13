package com.avisoft.e_commerce_api.service;

import com.avisoft.e_commerce_api.dto.PaymentDTO;
import com.avisoft.e_commerce_api.dto.PaymentRequestDTO;
import com.avisoft.e_commerce_api.entity.Payment;

import java.util.List;

public interface PaymentService {

    public Payment makePayment(PaymentRequestDTO dto);

    public List<PaymentDTO> getAllPayments();

    public List<Payment> getPaymentsByOrderId(Long orderId);
}
