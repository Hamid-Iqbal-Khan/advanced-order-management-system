🛒 Advanced Order & Inventory Management System (Project-3)

A production-ready Spring Boot REST API for managing Orders, Products, and Inventory, built using clean architecture, transactional consistency, and scalable backend design principles.

This project is designed to mirror real-world enterprise systems and is ideal for Senior Java / Spring Boot interviews.

🚀 Tech Stack

Java 21

Spring Boot 4.x

Spring Data JPA

Hibernate

PostgreSQL

Spring Validation

Swagger / OpenAPI 3

Lombok

Maven

🧱 Architecture Overview
Client (Swagger / Postman)
↓
Controller (REST Layer)
↓
Service (Business Logic)
↓
Repository (JPA)
↓
PostgreSQL

Supporting Layers

DTOs (API contracts)

Mapper (Entity ↔ DTO)

Specification (dynamic queries)

Global Exception Handling

🎯 Architecture Principles

Controllers contain NO business logic

Services contain ALL business rules

Entities are never exposed

DTO-based API communication

Transaction-safe inventory handling

Specification pattern for dynamic filtering

Pagination & sorting everywhere

Soft delete support

Optimistic locking for concurrency safety

📂 Project Structure
com.order_management
├── controller
│   └── OrderController
├── service
│   ├── OrderService
│   ├── ProductService
│   └── InventoryService
├── service.impl
│   ├── OrderServiceImpl
│   ├── ProductServiceImpl
│   └── InventoryServiceImpl
├── repository
│   ├── OrderRepository
│   ├── ProductRepository
│   └── InventoryRepository
├── specification
│   └── OrderSpecification
├── mapper
│   └── OrderMapper
├── dto
│   ├── OrderCreateRequest
│   ├── OrderResponse
│   ├── OrderItemRequest
│   └── OrderItemResponse
├── entity
│   ├── Order
│   ├── OrderItem
│   ├── Product
│   └── Inventory
├── exception
│   ├── OrderNotFoundException
│   ├── ProductNotFoundException
│   └── GlobalExceptionHandler
└── OrderManagementApplication

🔐 Core Features
✅ Order Management

Create order

Fetch all orders

Fetch order by ID

Cancel order

Order lifecycle: CREATED, CANCELLED, COMPLETED

✅ Inventory Management

Stock reservation during order creation

Stock rollback on cancellation

Optimistic locking using @Version

Prevents overselling

✅ Product Management

Soft delete (active / inactive products)

Price snapshot stored in order items

✅ Performance & Scalability

Pagination & sorting

Specification-based filtering

Index-friendly design

Stateless REST APIs

Transaction isolation

🔍 Swagger API Documentation
Swagger UI
http://localhost:8080/swagger-ui/index.html


OpenAPI Docs:

http://localhost:8080/v3/api-docs

🧪 Swagger API Testing Guide
🔹 1️⃣ Create Order

Endpoint

POST /api/orders


Request Body

{
"customerName": "Hamid Iqbal",
"items": [
{
"productId": 1,
"quantity": 2
}
]
}


Behavior

Validates product

Reserves inventory

Creates order & order items

Returns order details

🔹 2️⃣ Get All Orders
GET /api/orders


Returns all orders with items.

🔹 3️⃣ Get Order by ID
GET /api/orders/{id}


Returns 404 if not found.

🔹 4️⃣ Cancel Order
PUT /api/orders/{id}/cancel


Updates status to CANCELLED

Restores inventory

Prevents double cancellation

🔹 5️⃣ Search Orders (Specification + Pageable)
GET /api/orders/search


Query Params

status=CREATED
page=0
size=5
sort=createdAt,desc


⚠️ Important Swagger Note

Do NOT use the pageable JSON box.
Always use query parameters for pagination & sorting.

⚠️ Common Error Scenarios
Scenario	HTTP Status
Product not found	404
Order not found	404
Insufficient stock	400
Validation error	400
Duplicate key / integrity	409

Handled centrally using:

GlobalExceptionHandler

📌 ER Diagram (Conceptual)
Why ER Diagram?

Demonstrates data modeling skills

Shows ownership & normalization

Frequently asked in interviews

Entities & Relationships

Order

One customer

Multiple order items

OrderItem

Join entity

Stores:

product reference

quantity

price snapshot

Product

Sellable entity

Soft delete supported

Inventory

One-to-one with Product

Tracks available & reserved stock

Optimistic locking enabled

Cardinality
Relationship	Type
Order → OrderItem	One-to-Many
OrderItem → Product	Many-to-One
Product → Inventory	One-to-One
📌 System Design Diagram
Request Flow
Client (Swagger/Postman)
↓
OrderController
↓
OrderService (Business Rules)
↓
InventoryService (Stock Handling)
↓
Repositories (JPA)
↓
PostgreSQL

Key Design Decisions

Transactional order creation

Inventory reservation in same transaction

Optimistic locking for concurrency

Read scalability via pagination & sorting

🧠 Interview Q&A (Key Talking Points)

Why OrderItem table?
To break many-to-many and store quantity & price snapshot.

Why separate Inventory table?
Inventory changes frequently and needs concurrency control.

How do you prevent overselling?
Transactional reservation + optimistic locking.

Why soft delete?
Preserves historical data and auditability.

Why Specification instead of JPQL?
Dynamic, reusable, type-safe queries.

What if order creation fails?
Transaction rollback restores inventory.

How does it scale?

Pagination

Indexes

Stateless services

Isolated inventory

Microservices future?

Order Service

Inventory Service

Product Service

REST / event-driven communication

🧠 Final Interview Summary (Memorize This)

“This project follows clean architecture principles, ensures transactional consistency, prevents overselling using optimistic locking, and is designed to scale. It reflects real-world enterprise backend systems.”

✅ Status

✔ Production-ready
✔ Interview-ready
✔ Clean architecture
✔ Easily extendable (payments, shipping, users)

👨‍💻 Author

Hamid Iqbal Khan
Senior Java Backend Engineer
Spring Boot • Microservices • System Design