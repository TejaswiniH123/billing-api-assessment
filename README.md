Billing API (Spring Boot)

This project is a simple REST API built using Spring Boot for managing a basic billing system. It allows handling customers, invoices, and payments with some essential business rules.

Features

- Create and manage customers
- Create invoices linked to customers
- Record payments against invoices
- Automatic invoice status updates (PENDING, PARTIALLY_PAID, PAID)
- Basic validation for business rules such as:
  - Unique customer email
  - No negative or zero invoice amounts
  - No future payment dates
  - No overpayments

Tech Stack

- Java
- Spring Boot
- Spring Data JPA (Hibernate)
- H2 in-memory database
- Maven

Project Structure

com.example.billingapp
├── controller
├── service
├── repository
├── model
│ └── enums


API Endpoints

Customer
- POST /api/customers  
- GET /api/customers  
- GET /api/customers/{id}  

Invoice
- POST /api/invoices  
- GET /api/invoices  

Payment
- POST /api/payments  
- GET /api/payments  

How to Run
1. Clone the repository
2. Open the project in your IDE
3. Run the main class:
   BillingAppApplication.java

Or using Maven:
mvn spring-boot:run

Database

The project uses an H2 in-memory database.

Access it at:
http://localhost:8080/h2-console

Use the following settings:
- JDBC URL: jdbc:h2:mem:testdb
- Username: sa
- Password: (leave empty)

Notes

This project focuses on core backend functionality and business logic implementation. The goal was to keep the design simple, clean, and easy to understand.

Author
Tejaswini H
