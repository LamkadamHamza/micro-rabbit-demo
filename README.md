# Microservices RabbitMQ Demo

This project demonstrates a simple microservices architecture using:

- Spring Boot 3
- RabbitMQ (event-driven communication)
- MySQL
- Docker & Docker Compose
- Angular (coming next)

## Services

### Order Service
- REST API to create orders
- Stores data in MySQL
- Publishes `order.created` events to RabbitMQ

## Architecture

Order Service → RabbitMQ → Payment Service → Notification Service

## How to run

```bash
docker compose up --build
