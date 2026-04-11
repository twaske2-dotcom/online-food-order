package com.foodorder.food_ordering.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.food_ordering.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}