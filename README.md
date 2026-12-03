# DINEELITE – ONLINE FOOD ORDERING SYSTEM
## Full-Stack Food Ordering Web Application

---

## 1. Project Overview

DineElite is a full-stack online food ordering web application that allows customers to register, log in, browse a restaurant menu, add dishes to a cart, place orders, track their orders and view special offers. An admin page allows the restaurant to manage menu items.

The application is built with **Spring Boot** on the backend and **Thymeleaf + HTML, CSS and JavaScript** on the frontend. The frontend pages communicate with the backend through REST APIs, and the backend stores data in a **MySQL** database using Spring Data JPA.

### Live Demo

```text
https://online-food-order-jcmj.onrender.com/login
```

**Demo Login:** `demo@foodorder.com` / `demo123`

> The live demo runs on a free server with an in-memory database and sample data. The first load can take up to a minute, and any new orders or registrations reset when the server restarts.

---

## 2. Project Features

### A. Customer Features

- Customer Registration
- Customer Login
- Menu with Food Images
- Category Filters (Main Course, Thali, Desserts)
- Dish Search
- Add to Cart with Quantity Control
- Cart with Order Summary and Grand Total
- Delivery Details
- Place Order
- My Orders (Order History with Status Filters)
- Cancel Order
- Track Order by Order ID
- Offers and Discount Coupons

### B. Admin Features

- Admin Page
- Add New Menu Items
- Delete Menu Items

### C. Backend Features

- REST API Development
- Customer Registration and Login API
- Menu Item Management API
- Order Placement API
- Order Status Update API
- Order Cancellation API
- Spring Data JPA Repositories
- MySQL Database Integration
- Demo Profile with In-Memory H2 Database and Sample Data
- Docker Deployment

---

## 3. Technology Stack

### Frontend

- HTML5
- CSS3
- JavaScript (Fetch API)
- Thymeleaf Templates
- Local Storage (Cart and Session)

### Backend

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Lombok
- Maven

### Database

- MySQL (local)
- H2 Database (live demo)

### Deployment

- Docker
- Render

### Development Tools

- IntelliJ IDEA / Spring Tool Suite
- MySQL Workbench
- Git
- GitHub
- Maven

---

## 4. Project Architecture

The application follows a client-server (MVC) architecture.

```text
               DINEELITE FOOD ORDERING
                         |
                         v
        Web Pages (Thymeleaf + HTML/CSS/JS)
                         |
                         |
              REST API / HTTP / JSON
                         |
                         v
               Spring Boot Backend
                         |
          +--------------+--------------+
          |              |              |
          v              v              v
    Page Controller  REST Controllers  Repositories
                         |
                         v
                Spring Data JPA
                         |
                         v
                     Database
                         |
              +----------+----------+
              |                     |
              v                     v
        MySQL (local)        H2 (live demo)
```

---

## 5. Complete Project Structure

```text
online-food-order/
│
├── .gitattributes
├── .gitignore
├── Dockerfile
├── Food Ordering
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
├── screenshots/
│   ├── cart.jpg
│   ├── login.jpg
│   ├── menu.jpg
│   ├── offers.jpg
│   ├── orders.jpg
│   ├── register.jpg
│   └── track.jpg
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── foodorder/
    │   │           ├── food_ordering/
    │   │           │   ├── FoodOrderingApplication.java
    │   │           │   ├── config/
    │   │           │   │   └── DemoDataLoader.java
    │   │           │   │
    │   │           │   ├── controller/
    │   │           │   │   ├── CustomerController.java
    │   │           │   │   ├── MenuItemController.java
    │   │           │   │   ├── OrdersController.java
    │   │           │   │   └── PageController.java
    │   │           │   │
    │   │           │   └── repository/
    │   │           │       ├── CustomerRepository.java
    │   │           │       ├── MenuItemRepository.java
    │   │           │       ├── OrdersRepository.java
    │   │           │       ├── PaymentRepository.java
    │   │           │       └── RestaurantRepository.java
    │   │           │
    │   │           └── model/
    │   │               ├── Customer.java
    │   │               ├── MenuItem.java
    │   │               ├── OrderItems.java
    │   │               ├── Orders.java
    │   │               ├── Payment.java
    │   │               └── Restaurant.java
    │   │
    │   └── resources/
    │       ├── application-demo.properties
    │       ├── application.properties
    │       ├── static/
    │       │   ├── images/
    │       │   │   ├── egg-masala.jpg
    │       │   │   └── food/
    │       │   │       ├── chicken-biryani.jpg
    │       │   │       ├── gulab-jamun.jpg
    │       │   │       ├── maharashtrian-thali.jpg
    │       │   │       └── paneer-butter-masala.jpg
    │       │   │
    │       │   └── videos/
    │       │       └── bg-video.mp4
    │       │
    │       └── templates/
    │           ├── admin.html
    │           ├── cart.html
    │           ├── login.html
    │           ├── menu.html
    │           ├── offers.html
    │           ├── orders.html
    │           ├── register.html
    │           └── track.html
    │
    └── test/
        └── java/
            └── com/
                └── foodorder/
                    └── food_ordering/
                        └── FoodOrderingApplicationTests.java
```

---

## 6. Prerequisites

### Required Software

- Java JDK 17
- Maven (or the included Maven Wrapper)
- MySQL Server
- Git

---

## 7. Setup and Run

### Step 1: Clone the Repository

```bash
git clone https://github.com/twaske2-dotcom/online-food-order.git
cd online-food-order
```

### Step 2: Create the Database

```sql
CREATE DATABASE FoodOrderingDB;
```

### Step 3: Set the Database Password

The MySQL password is read from an environment variable.

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

**Linux/macOS:**

```bash
export DB_PASSWORD=your_mysql_password
```

### Step 4: Run the Application

**Windows PowerShell:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw spring-boot:run
```

### Application URL

```text
http://localhost:8080
```

### Run Without MySQL (Demo Mode)

Runs with an in-memory database and sample menu data.

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=demo
```

---

## 8. Configuration

### Configuration Files

```text
src/main/resources/application.properties        # MySQL (local)
src/main/resources/application-demo.properties   # H2 (live demo)
```

### Environment Variables

| Variable | Description | Default |
|---|---|---|
| `DB_URL` | MySQL connection URL | `jdbc:mysql://localhost:3306/FoodOrderingDB` |
| `DB_USERNAME` | MySQL username | `root` |
| `DB_PASSWORD` | MySQL password | (empty) |
| `PORT` | Server port | `8080` |
| `SPRING_PROFILES_ACTIVE` | Set to `demo` for sample data | – |

---

## 9. Pages Overview

| Page | URL |
|---|---|
| Login | `/login` |
| Register | `/register` |
| Menu | `/menu` |
| Cart | `/cart` |
| My Orders | `/orders` |
| Track Order | `/track` |
| Offers | `/offers` |
| Admin | `/admin` |

---

## 10. API Overview

### Customer

```text
POST /api/customer/register
POST /api/customer/login
```

### Menu

```text
GET    /api/menu
POST   /api/menu
DELETE /api/menu/{id}
```

### Orders

```text
GET  /api/orders
GET  /api/orders/{id}
POST /api/orders
PUT  /api/orders/{id}/status
PUT  /api/orders/{id}/cancel
```

---

## 11. Database

### Database Technology

- Spring Data JPA
- Hibernate

### Main Entity Classes

- Customer
- Restaurant
- MenuItem
- Orders
- OrderItems
- Payment

---

## 12. Deployment

The application is deployed on **Render** using Docker.

- The `Dockerfile` builds the project with Maven and runs it on Java 17.
- On Render, the `demo` profile is active, so the app runs with an in-memory database and sample data.

---

## 13. Output Screenshots

### Login

![Login](screenshots/login.jpg)

### Register

![Register](screenshots/register.jpg)

### Menu

![Menu](screenshots/menu.jpg)

### Cart

![Cart](screenshots/cart.jpg)

### My Orders

![My Orders](screenshots/orders.jpg)

### Track Order

![Track Order](screenshots/track.jpg)

### Offers

![Offers](screenshots/offers.jpg)

---

## 14. Future Enhancements

- Password Encryption (BCrypt) and Spring Security
- Server-Side Admin Authentication
- Online Payment Gateway Integration
- Real-Time Order Tracking
- Restaurant Ratings and Reviews
- Email / SMS Order Notifications
- Multiple Restaurants Support

---

## 15. Conclusion

DineElite is a full-stack online food ordering system that brings menu browsing, cart management, order placement, order tracking and offers into a single web application.

The project combines Spring Boot, Spring Data JPA, MySQL, Thymeleaf and JavaScript, and is deployed live on Render using Docker.

---

## Author

**Tejas Sunil Waske** – MCA, Jain University, Bangalore

---

**END OF README**
