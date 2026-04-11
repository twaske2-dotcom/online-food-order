package com.foodorder.food_ordering.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.food_ordering.model.Customer;
import com.foodorder.food_ordering.model.Orders;
import com.foodorder.food_ordering.model.Restaurant;
import com.foodorder.food_ordering.repository.CustomerRepository;
import com.foodorder.food_ordering.repository.OrdersRepository;
import com.foodorder.food_ordering.repository.RestaurantRepository;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {

    @Autowired
    OrdersRepository ordersRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    RestaurantRepository restaurantRepository;

    @GetMapping
    public List<Orders> getAllOrders() {
        return ordersRepository.findAll();
    }

    // ── NEW: Get single order by ID ──
    @GetMapping("/{id}")
    public ResponseEntity<Orders> getOrderById(@PathVariable Long id) {
        return ordersRepository.findById(id)
            .map(order -> ResponseEntity.ok(order))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Orders placeOrder(@RequestBody OrderRequest req) {
        Orders order = new Orders();

        Customer customer = customerRepository.findById(req.customerId).orElse(null);
        Restaurant restaurant = restaurantRepository.findById(req.restaurantId).orElse(null);

        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.setDeliveryAddress(req.deliveryAddress);
        order.setTotalAmount(req.totalAmount);
        order.setStatus("Placed");
        order.setOrderDate(LocalDateTime.now());

        return ordersRepository.save(order);
    }

    @PutMapping("/{id}/status")
    public Orders updateStatus(@PathVariable Long id, @RequestParam String status) {
        Orders order = ordersRepository.findById(id).get();
        order.setStatus(status);
        return ordersRepository.save(order);
    }

    // ── NEW: Cancel order ──
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Orders> cancelOrder(@PathVariable Long id) {
        return ordersRepository.findById(id).map(order -> {
            order.setStatus("Cancelled");
            return ResponseEntity.ok(ordersRepository.save(order));
        }).orElse(ResponseEntity.notFound().build());
    }

    static class OrderRequest {
        public Long customerId;
        public Long restaurantId;
        public String deliveryAddress;
        public Double totalAmount;
        public String paymentMethod;
    }
}