package com.example.ecommerceorderservicespring.repository;

import com.example.ecommerceorderservicespring.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
}
