# E-commerce Backend — Codomax Module 06 Java Capstone

A multi-tier Spring Boot REST API for a small e-commerce system. It demonstrates product management,
customer registration, order placement, stock validation, persistence, and REST API error handling.

## Technology stack
- Java 17
- Spring Boot 3.3.5
- Spring Web / REST
- Spring Data JPA and Hibernate
- H2 in-memory database
- Maven
- Jakarta Bean Validation

## Architecture

`Client (Postman) → Controller → Service → Repository → H2 Database`

- **Controller:** accepts HTTP requests and returns responses.
- **Service:** contains business rules, such as checking stock and calculating totals.
- **Repository:** uses Spring Data JPA to access the database.
- **Entity:** represents database tables.
- **DTO:** defines the request body for placing an order.
- **Exception handler:** returns readable 400 and 404 responses.

## Run in Eclipse
1. Extract the ZIP file.
2. Open Eclipse and choose **File → Import → Maven → Existing Maven Projects**.
3. Browse to the extracted `Codomax_Module_06_Java_Capstone` folder.
4. Select the project and click **Finish**.
5. Right-click the project → **Maven → Update Project**.
6. Confirm the project JRE is Java 17.
7. Run `EcommerceApplication.java` as **Java Application** or **Spring Boot App**.
8. Wait until the console shows that Tomcat has started on port 8080.

First Maven import needs internet access to download dependencies.

## Database
This starter uses an H2 in-memory database. Tables are created automatically by Hibernate.
Open `http://localhost:8080/h2-console` while the application is running:
- JDBC URL: `jdbc:h2:mem:ecommerce_db`
- User Name: `sa`
- Password: leave blank

Data is reset when the application restarts.

## REST API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/products` | Add a product |
| GET | `/api/products` | List products |
| GET | `/api/products/{id}` | Get one product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |
| POST | `/api/customers` | Register a customer |
| GET | `/api/customers` | List customers |
| GET | `/api/customers/{id}` | Get one customer |
| POST | `/api/orders` | Place an order |
| GET | `/api/orders` | List orders |
| GET | `/api/orders/{id}` | Get one order |
| GET | `/api/orders/customer/{customerId}` | List a customer's orders |

## Test with Postman

Base URL: `http://localhost:8080`

### 1. Create a product
`POST /api/products`
```json
{
  "name": "Wireless Mouse",
  "description": "USB wireless mouse",
  "price": 799.00,
  "stockQuantity": 20
}
```

### 2. Register a customer
`POST /api/customers`
```json
{
  "name": "Aarav Patil",
  "email": "aarav@example.com",
  "address": "Pune, Maharashtra"
}
```

### 3. Place an order
`POST /api/orders`
```json
{
  "customerId": 1,
  "items": [
    { "productId": 1, "quantity": 2 }
  ]
}
```
The service checks available stock, reduces stock, and calculates the order total.

## Notes and scope
This is an educational capstone starter. It does not include login/security, payment gateway,
shipping integration, a frontend, or persistent production database configuration. Order records
store the customer and total; individual order-line records are not yet persisted. Add those
features only if required by your mentor or evaluation rubric.

## Build
Run `mvn clean package` from the project folder.
