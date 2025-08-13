package com.avisoft.e_commerce_api.controller;

import com.avisoft.e_commerce_api.dto.OrderRequestDTO;
import com.avisoft.e_commerce_api.dto.OrderResponseDTO;
import com.avisoft.e_commerce_api.entity.Order;
import com.avisoft.e_commerce_api.service.impl.OrderServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderServiceImpl orderService;

    //Place order
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody OrderRequestDTO request){
        return ResponseEntity.ok(orderService.placeOrder(request));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

//    @GetMapping("/user/{userId}")
//    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable Long userId){
//        return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
//    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByUserId(@PathVariable Long userId) {
        List<OrderResponseDTO> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<Order> cancelOrder(@PathVariable Long id){
        return ResponseEntity.ok(orderService.cancelOrder(id));
    }
}
