package com.foodorder.food_ordering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodOrderingApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(FoodOrderingApplication.class, args);
        
        // Open the browser automatically only when running locally on Windows
        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("win") && System.getenv("PORT") == null) {
            Thread.sleep(3000);
            Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start",
                         "http://localhost:8080/login"});
        }
    }
}