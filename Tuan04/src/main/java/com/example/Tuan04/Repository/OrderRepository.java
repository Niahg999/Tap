package com.example.Tuan04.Repository;

import com.example.Tuan04.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
