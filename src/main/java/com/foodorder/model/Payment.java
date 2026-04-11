package com.foodorder.food_ordering.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId; 

    @OneToOne
    @JoinColumn(name = "order_id")
    private Orders order;

    private LocalDateTime paymentDate;
    private Double amount;
    private String paymentMethod;
    private String paymentStatus;
}