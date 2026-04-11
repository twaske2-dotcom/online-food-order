package com.foodorder.food_ordering.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.food_ordering.model.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}