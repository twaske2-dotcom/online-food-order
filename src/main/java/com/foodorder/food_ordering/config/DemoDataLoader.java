package com.foodorder.food_ordering.config;

import com.foodorder.food_ordering.model.Customer;
import com.foodorder.food_ordering.model.MenuItem;
import com.foodorder.food_ordering.model.Restaurant;
import com.foodorder.food_ordering.repository.CustomerRepository;
import com.foodorder.food_ordering.repository.MenuItemRepository;
import com.foodorder.food_ordering.repository.RestaurantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/** Loads sample data when the app runs with the "demo" profile. */
@Component
@Profile("demo")
public class DemoDataLoader implements CommandLineRunner {

    private final RestaurantRepository restaurants;
    private final MenuItemRepository menuItems;
    private final CustomerRepository customers;

    public DemoDataLoader(RestaurantRepository restaurants,
                          MenuItemRepository menuItems,
                          CustomerRepository customers) {
        this.restaurants = restaurants;
        this.menuItems = menuItems;
        this.customers = customers;
    }

    @Override
    public void run(String... args) {
        Restaurant r = new Restaurant();
        r.setRestaurantName("Dine Elite");
        r.setLocation("Bengaluru");
        r.setPhone("9000000000");
        r.setCuisineType("Indian");
        r = restaurants.save(r);

        addItem(r, "Chicken Biryani", "Fragrant basmati rice slow-cooked with spiced chicken", 249.0, "Main Course", "/images/food/chicken-biryani.jpg");
        addItem(r, "Paneer Butter Masala", "Soft paneer cubes in a rich, creamy tomato gravy", 219.0, "Main Course", "/images/food/paneer-butter-masala.jpg");
        addItem(r, "Maharashtrian Thali", "A complete meal with bhaji, dal, rice, chapati and sweet", 299.0, "Thali", "/images/food/maharashtrian-thali.jpg");
        addItem(r, "Egg Masala", "Boiled eggs cooked in a spicy onion-tomato masala", 179.0, "Main Course", "/images/egg-masala.jpg");
        addItem(r, "Gulab Jamun", "Soft milk dumplings soaked in rose-flavoured sugar syrup", 99.0, "Desserts", "/images/food/gulab-jamun.jpg");

        Customer demo = new Customer();
        demo.setFullName("Demo User");
        demo.setEmail("demo@foodorder.com");
        demo.setPhone("9000000001");
        demo.setPassword("demo123");
        demo.setAddress("Bengaluru");
        demo.setRole("CUSTOMER");
        demo.setCreatedAt(LocalDateTime.now());
        customers.save(demo);
    }

    private void addItem(Restaurant r, String name, String desc, double price, String category, String image) {
        MenuItem m = new MenuItem();
        m.setItemName(name);
        m.setDescription(desc);
        m.setPrice(price);
        m.setCategory(category);
        m.setIsAvailable(true);
        m.setImageUrl(image);
        m.setRestaurant(r);
        menuItems.save(m);
    }
}
