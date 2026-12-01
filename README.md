# ecommerce-cqrs-springboot-kafka
# Order & Product Microservices — CQRS with Spring Boot & Apache Kafka

Microservices project managing **Orders** and **Products** using the **CQRS (Command Query Responsibility Segregation)** pattern, **Spring Boot**, and **Apache Kafka** for asynchronous event-driven communication.

## Architecture Overview
- **Order Service:** Handles order commands (creation, updates, status changes) and publishes domain events to Kafka.
- **Product Service:** Manages product catalog commands, stock/pricing updates, and emits product events.
- **CQRS Separation:** Separates write operations (Commands) from read projections/queries (Queries) to improve scalability and maintainability.
- **Apache Kafka:** Decouples services through event streaming and asynchronous state synchronization.

## Tech Stack
- **Java & Spring Boot**
- **Apache Kafka**
- **CQRS Pattern** (Commands, Queries, Events)
- **Docker / Docker Compose** *(if applicable)*