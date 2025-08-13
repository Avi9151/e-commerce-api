package com.avisoft.e_commerce_api.repository;

import com.avisoft.e_commerce_api.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
