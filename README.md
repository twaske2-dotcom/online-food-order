# Online Food Ordering System

A full-stack food ordering web application built with **Spring Boot**, **Spring Data JPA**, **Thymeleaf** and **MySQL**.
Users can register, log in, browse the menu, add items to a cart, place orders, track them and view special offers.
An admin page lets the restaurant manage menu items.

## Features
- Customer registration and login
- Menu with categories and search
- Cart and order placement
- Order tracking and order history (with cancel option)
- Offers page
- Admin page to add / remove menu items
- REST APIs: `/api/menu`, `/api/orders`, `/api/customer`

## Tech Stack
Java 17 · Spring Boot · Spring Data JPA · Thymeleaf · MySQL · HTML · CSS · JavaScript

## Live Demo
The live demo runs with an in-memory database and sample data, so any changes reset when the server restarts.

Demo login: `demo@foodorder.com` / `demo123`

> Hosted on a free server — the first load can take up to a minute while it wakes up.

## Run Locally
1. Create a MySQL database named `FoodOrderingDB`.
2. Set your MySQL password as an environment variable: `DB_PASSWORD=your_password`
3. Run: `./mvnw spring-boot:run`
4. Open `http://localhost:8080`

To run without MySQL (sample data, in-memory database):
```
./mvnw spring-boot:run -Dspring-boot.run.profiles=demo
```

## Author
Tejas Sunil Waske
