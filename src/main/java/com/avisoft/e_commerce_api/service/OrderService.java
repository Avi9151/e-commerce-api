package com.avisoft.e_commerce_api.service;

import com.avisoft.e_commerce_api.dto.OrderRequestDTO;
import com.avisoft.e_commerce_api.dto.OrderResponseDTO;
import com.avisoft.e_commerce_api.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderService {

    public Order placeOrder(OrderRequestDTO request);

    public List<Order> getAllOrders();

    public Optional<Order> getOrderById(Long id);

    public List<OrderResponseDTO> getOrdersByUserId(Long userId);

    public Order cancelOrder(Long id);
}
