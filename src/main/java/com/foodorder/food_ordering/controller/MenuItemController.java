package com.foodorder.food_ordering.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.food_ordering.model.MenuItem;
import com.foodorder.food_ordering.repository.MenuItemRepository;

@RestController
@RequestMapping("/api/menu")
public class MenuItemController {

    @Autowired
    MenuItemRepository menuItemRepository;

    @GetMapping
    public List<MenuItem> getAllItems() {
        return menuItemRepository.findByIsAvailableTrue();
    }

    @PostMapping
    public MenuItem addItem(@RequestBody MenuItem item) {
        return menuItemRepository.save(item);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        menuItemRepository.deleteById(id);
        return "Item deleted!";
    }
}