package com.avisoft.e_commerce_api.service.impl;

import com.avisoft.e_commerce_api.dto.*;
import com.avisoft.e_commerce_api.entity.Order;
import com.avisoft.e_commerce_api.entity.OrderStatus;
import com.avisoft.e_commerce_api.entity.Payment;
import com.avisoft.e_commerce_api.repository.OrderRepository;
import com.avisoft.e_commerce_api.repository.PaymentRepository;
import com.avisoft.e_commerce_api.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public Payment makePayment(PaymentRequestDTO dto) {
        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == OrderStatus.COMPLETE){
            throw new RuntimeException("Order already paid.");
        }

        Payment payment = new Payment();
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setOrder(order);

        //save payment
        Payment savedPayment = paymentRepository.save(payment);

        //Update order status to complete.
        order.setStatus(OrderStatus.COMPLETE);
        orderRepository.save(order);

        return savedPayment;
    }

    @Override
    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(payment -> {
                    PaymentDTO dto = new PaymentDTO();
                    dto.setId(payment.getId());
                    dto.setAmount(payment.getAmount());
                    dto.setPaymentDate(payment.getPaymentDate().toString());
                    dto.setPaymentMethod(String.valueOf(payment.getPaymentMethod()));

                    //Map order
                    OrderSummaryDTO orderDTO = new OrderSummaryDTO();
                    orderDTO.setId(payment.getOrder().getId());
                    orderDTO.setOrderDate(payment.getOrder().getOrderDate().toString());
                    orderDTO.setTotalAmount(payment.getOrder().getTotalAmount());
                    orderDTO.setStatus(String.valueOf(payment.getOrder().getStatus()));

                    // Map User
                    UserSummaryDTO userDTO = new UserSummaryDTO();
                    userDTO.setId(payment.getOrder().getUser().getId());
                    userDTO.setName(payment.getOrder().getUser().getName());
                    userDTO.setEmail(payment.getOrder().getUser().getEmail());
                    orderDTO.setUser(userDTO);

                    // Map Items
                    orderDTO.setItems(payment.getOrder().getItems().stream().map(item -> {
                        OrderItemDTO itemDTO = new OrderItemDTO();
                        itemDTO.setId(item.getId());
                        itemDTO.setQuantity(item.getQuantity());

                        ProductDTO productDTO = new ProductDTO();
                        productDTO.setId(item.getProduct().getId());
                        productDTO.setName(item.getProduct().getName());
                        productDTO.setPrice(item.getProduct().getPrice());
                        productDTO.setCategory(item.getProduct().getCategory());

                        itemDTO.setProduct(productDTO);
                        return itemDTO;

                    }) .collect(Collectors.toList()));
                    dto.setOrder(orderDTO);
                    return dto;

                }) .collect(Collectors.toList());
    }

    @Override
    public List<Payment> getPaymentsByOrderId(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return paymentRepository.findByOrder(order);
    }
}
