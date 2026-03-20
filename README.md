# SmartCourier (SCMS) - Dockerized Microservices

## Run
docker-compose up --build

## Services
- Eureka: http://localhost:8761
- Gateway: http://localhost:8080
- Auth: http://localhost:8081
- Delivery: http://localhost:8082
- Tracking: http://localhost:8083
- Admin: http://localhost:8084

Swagger:
http://localhost:<port>/swagger-ui.html

SmartCourier Delivery Management System (SCMS)
Overview
SmartCourier is a Spring Boot Microservices-based backend system designed to manage courier deliveries efficiently. It supports authentication, delivery management, tracking, and admin monitoring, all deployed using Docker.
Tech Stack
Layer	Technology
Backend	Java 17, Spring Boot
Microservices	Spring Cloud (Eureka, Gateway)
Security	Spring Security + JWT
Database	MySQL
ORM	JPA / Hibernate
Build Tool	Maven
Containerization	Docker + Docker Compose
API Testing	Postman
Documentation	Swagger (OpenAPI)
Microservices
Eureka Server (8761) - Service Registry
API Gateway (8080) - Routing
Auth Service (8081) - Authentication
Delivery Service (8082) - Delivery Management
Tracking Service (8083) - Tracking
Admin Service (8084) - Monitoring
Database Design
Database: courier_db

Auth Tables: users, roles
Delivery Tables: deliveries, packages, addresses
Tracking Tables: tracking_events, documents, delivery_proofs
Admin: Reads all tables
Entity Relationships
User (1) -> (M) Delivery
Delivery (1) -> (1) Package
Delivery (1) -> (2) Address
Delivery (1) -> (M) TrackingEvent
Delivery (1) -> (1) DeliveryProof
Workflow
Customer Flow:
Signup/Login -> Create Delivery -> Track -> Delivered

Admin Flow:
Login -> Monitor -> Handle Exceptions

Delivery Lifecycle
Draft -> Booked -> Picked Up -> In Transit -> Out for Delivery -> Delivered

Exceptions: Delayed / Failed / Returned

Security Flow
Login -> JWT Generated -> Token Passed -> Gateway Validates -> Access Granted

Docker Setup
Run using: docker-compose up --build

Features
Auth: Signup, Login, JWT
Delivery: Create, Update, Fetch
Tracking: Track, Add Events
Admin: View, Handle Exceptions
