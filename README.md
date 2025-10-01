Synapse Delivery Engine - Distributed User Notification Service
Synapse Delivery Engine is a scalable, distributed service for handling user notifications asynchronously. It is built with Java 17, Spring Boot, and RabbitMQ to demonstrate a modern, microservices-friendly architecture.

Features
Asynchronous Processing: Notifications are not processed in-line. Instead, they are published to a message queue (RabbitMQ) and handled by worker processes.

Scalability: The consumer (worker) instances can be scaled independently to handle high volumes of notifications.

Resilience: By using a message queue, the service can handle temporary outages of downstream services without losing notifications.

REST API: A simple REST endpoint is provided to submit notification requests.

Concurrency: Uses Java's virtual threads for efficient, high-concurrency processing of notifications.

Containerized: Comes with a Dockerfile for easy deployment.

Project Structure
.
├── Dockerfile
├── pom.xml
├── README.md
└── src
└── main
├── java
│   └── com
│       └── synapse
│           └── engine
│               ├── SynapseDeliveryEngineApplication.java (Main Class)
│               ├── config
│               │   └── RabbitMQConfig.java
│               ├── consumer
│               │   └── NotificationConsumer.java (Worker)
│               ├── controller
│               │   └── NotificationController.java (REST API)
│               ├── dto
│               │   └── NotificationDTO.java
│               ├── producer
│               │   └── NotificationProducer.java
│               └── service
│                   └── NotificationService.java
└── resources
├── application.properties
└── log4j2.xml

Getting Started
Prerequisites
Java 17 or later

Apache Maven

Docker and Docker Compose

Running with Docker (Recommended)
Start RabbitMQ:
A docker-compose.yml is provided for convenience to start a RabbitMQ instance.

version: '3.8'
services:
rabbitmq:
image: "rabbitmq:3.12-management"
ports:
- "5672:5672"  # AMQP port
- "15672:15672" # Management UI
environment:
RABBITMQ_DEFAULT_USER: guest
RABBITMQ_DEFAULT_PASS: guest

Save the above as docker-compose.yml and run:

docker-compose up -d

Build the application:
Package the application into a JAR file using Maven.

mvn clean package

Build the Docker image:

docker build -t synapse-delivery-engine .

Run the application container:

docker run -p 8080:8080 --name synapse-engine --network host synapse-delivery-engine

Note: --network host is used to easily connect to RabbitMQ running on localhost. In a production setup, you would use a dedicated network and service discovery.

How to Use
Send a POST request to the notification endpoint:

URL: http://localhost:8080/api/v1/notifications

Method: POST

Headers: Content-Type: application/json

Body:

{
"recipient": "user@example.com",
"subject": "Welcome!",
"message": "Thank you for signing up."
}

Response:
You will receive an HTTP 202 Accepted response immediately. Check the application logs to see the consumer pick up and process the message after a short delay.

2024-10-01 19:55:10.123 [http-nio-8080-exec-1] INFO  com.synapse.engine.controller.NotificationController - Received notification request for recipient: user@example.com
2024-10-01 19:55:10.125 [http-nio-8080-exec-1] INFO  com.synapse.engine.service.NotificationService - Publishing notification to the queue for recipient: user@example.com
...
2024-10-01 19:55:10.130 [org.springframework.amqp.rabbit.RabbitListenerEndpointContainer#0-1] INFO  com.synapse.engine.consumer.NotificationConsumer - Received message from queue: NotificationDTO(recipient=user@example.com, subject=Welcome!, message=Thank you for signing up.)
2024-10-01 19:55:10.132 [pool-2-thread-1] INFO  com.synapse.engine.consumer.NotificationConsumer - Processing notification for: user@example.com
2024-10-01 19:55:12.135 [pool-2-thread-1] INFO  com.synapse.engine.consumer.NotificationConsumer - Successfully processed notification for: user@example.com
