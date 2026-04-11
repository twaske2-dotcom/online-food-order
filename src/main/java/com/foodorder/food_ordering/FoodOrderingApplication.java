package com.foodorder.food_ordering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodOrderingApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(FoodOrderingApplication.class, args);
        
        // Wait for server to start then open browser
        Thread.sleep(3000);
        Runtime runtime = Runtime.getRuntime();
        runtime.exec(new String[]{"cmd", "/c", "start", 
                     "http://localhost:8080/login"});
    }
}