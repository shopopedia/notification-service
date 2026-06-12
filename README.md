# Notification Service

Spring Boot service for consuming order-created events from Kafka and handling notification workflows.

## What it does

- Starts a Spring Boot application
- Exposes a simple health endpoint at `GET /health`
- Consumes `OrderCreatedEvent` messages from Kafka topic `order-created-topic`
- Uses Kafka consumer group `notification-service-group`

## Tech Stack

- Java 21
- Spring Boot 3.3.13
- Spring Web
- Spring Actuator
- Spring Validation
- Spring Kafka
- Spring Cloud Netflix Eureka Client

## Project Structure

```text
src/main/java/com/shopopedia/notification
├── NotificationServiceApplication.java
├── controller/NotificationHealthController.java
└── event
    ├── OrderCreatedConsumer.java
    └── OrderCreatedEvent.java
```

## Prerequisites

- JDK 21
- Kafka broker available and reachable
- Maven Central access for dependency resolution

## Run the service

Using the Gradle wrapper:

```bash
./gradlew bootRun
```

Run tests:

```bash
./gradlew test
```

Build the application jar:

```bash
./gradlew clean build
```

## API

### Health check

`GET /health`

Response:

```text
notification-service is running
```

## Kafka contract

The consumer listens on:

- Topic: `order-created-topic`
- Group: `notification-service-group`

Expected event shape:

```java
OrderCreatedEvent(
    String eventType,
    Long orderId,
    Long userId,
    Double amount,
    LocalDateTime timestamp
)
```

## Notes

- The current consumer prints received order details to standard output.
- If you add notification delivery logic later, document required environment variables and external services here.

