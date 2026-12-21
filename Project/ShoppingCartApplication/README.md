# Shopping Cart Management System

## Project Overview

The Shopping Cart Management System is a backend REST API application developed using Java and Spring Boot. It allows users to manage products, add products to a shopping cart, update cart quantities, and complete checkout.

## Technologies Used

- Java 21
- Spring Boot 4.2.1
- Spring Data JPA
- MySQL
- Maven
- REST APIs
- Postman
- IntelliJ IDEA

## Features

1. Add Products
2. Update Products
3. View Products
4. Add Products to Cart
5. View Shopping Cart
6. Update Cart Quantity
7. Remove Cart Items
8. Calculate Cart Total
9. Final Checkout
10. View Order Details

## Project Structure

```text
src/main/java/com/shoppingcart/shoppingcartapplication/
├── controller/
├── dto/
├── model/
├── repository/
├── service/
└── ShoppingCartApplication.java
```

## Database

Database Name: `shopping_cart_db`

Main tables:

- products
- carts
- cart_items
- customer_orders
- order_items

## API Endpoints

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Add a product |
| GET | `/api/products` | View all products |
| GET | `/api/products/{id}` | View product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

### Cart APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/cart/items` | Add product to cart |
| GET | `/api/cart` | View cart |
| PUT | `/api/cart/items/{itemId}` | Update cart quantity |
| DELETE | `/api/cart/items/{itemId}` | Remove cart item |
| DELETE | `/api/cart` | Clear cart |

### Checkout APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/checkout` | Complete checkout |
| GET | `/api/checkout/{orderId}` | View order details |

## How to Run

1. Clone or download the repository.
2. Create the MySQL database:

```sql
CREATE DATABASE shopping_cart_db;
```

3. Configure your database username and password.
4. Set the environment variable `DB_PASSWORD`.
5. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

Application URL:

`http://localhost:8080`

## Testing

All REST API endpoints were tested using Postman.

The application supports product management, cart operations, checkout, order creation, and stock reduction.

## Author

Pranav Hari R S