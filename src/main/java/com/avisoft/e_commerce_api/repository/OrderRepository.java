package com.avisoft.e_commerce_api.repository;


import com.avisoft.e_commerce_api.entity.Order;
import com.avisoft.e_commerce_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
