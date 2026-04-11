package com.foodorder.food_ordering.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.food_ordering.model.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Long> {
    List<Orders> findByCustomerCustomerId(Long customerId);
}