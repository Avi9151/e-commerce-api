package com.avisoft.e_commerce_api.controller;

import com.avisoft.e_commerce_api.dto.PaymentDTO;
import com.avisoft.e_commerce_api.dto.PaymentRequestDTO;
import com.avisoft.e_commerce_api.entity.Payment;
import com.avisoft.e_commerce_api.service.impl.PaymentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentServiceImpl paymentService;

    //make payment
    @PostMapping
    public ResponseEntity<Payment> makePayment(@RequestBody PaymentRequestDTO dto){
        return ResponseEntity.ok(paymentService.makePayment(dto));
    }

    @GetMapping
    private ResponseEntity<List<PaymentDTO>> getAllPayments(){
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Payment>> getPaymentsByOrderId(@PathVariable Long orderId){
        return ResponseEntity.ok(paymentService.getPaymentsByOrderId(orderId));
    }
}
