# RAI PoS (Robust Atomic Inventory)

RAI PoS is a backend Point-of-Sale system built with Java Spring Boot and PostgreSQL. It is designed to handle high-concurrency retail environments where multiple transactions occur simultaneously.

The core focus of this project is data integrity. It uses **Optimistic Locking** to prevent "race conditions" (selling the same item to two people at the exact same time) and the **Strategy Design Pattern** to handle flexible payment processing logic.

## Technical Stack

* **Language:** Java 17+
* **Framework:** Spring Boot 3 (Web, JPA, Validation)
* **Database:** PostgreSQL (Running in Docker)
* **Documentation:** Swagger UI / OpenAPI
* **Build Tool:** Maven

## Key Features

### 1. Inventory Management (CRUD)

* Full Create, Read, Update, Delete lifecycle for products.
* Automatic inventory initialization when new products are added.
* Transactional rollback ensures that if an inventory record fails to save, the product creation is cancelled.

### 2. Concurrent Sale Processing

* Handles multiple transactions simultaneously.
* Uses **Optimistic Locking** (`@Version`) to detect if stock has changed during a transaction.
* Prevents overselling inventory (stock cannot go below zero).

### 3. Modular Payment System

* Implements the **Strategy Design Pattern**.
* Decouples payment logic (Cash vs. Credit Card) from the main sales service.
* Allows for easy addition of new payment methods (e.g., Bitcoin) without modifying existing code.

## Architecture

The application follows a standard layered architecture:

* **Controller Layer:** Handles HTTP requests and input validation.
* **Service Layer:** Contains business logic and transaction management.
* **Repository Layer:** Manages direct database interactions using Spring Data JPA.
* **Database:** Dockerized PostgreSQL instance running on WSL (Windows Subsystem for Linux).

## Installation & Setup

### Prerequisites

* Java 17 or higher
* Docker & Docker Compose
* Maven

### Running the Database

This project uses Docker to host the database. Run the following command in the project root:

```bash
docker-compose up -d

```

### Running the Application

Once the database is active, start the Spring Boot application:

```bash
mvn spring-boot:run

```

## API Documentation

The API is fully documented using Swagger UI. When the application is running, you can access the interactive dashboard at:

`http://localhost:8080/swagger-ui/index.html`

### Primary Endpoints

* **POST** `/api/sales/checkout` - Process a new sale transaction.
* **GET** `/api/products` - List all available products.
* **POST** `/api/products` - Add a new product to inventory.
* **PUT** `/api/products/{sku}` - Update product details (price, description).
* **DELETE** `/api/products/{sku}` - Remove a product and its inventory.

## Security Note

This project is currently configured for development and demonstration.

* **Swagger UI:** Enabled for ease of testing. In a production environment, this endpoint should be restricted to internal networks to prevent reconnaissance.
* **Authentication:** Currently open. Future improvements would involve adding Spring Security with JWT (JSON Web Tokens) to secure administrative endpoints.

---

*Developed by Jiro Reano*