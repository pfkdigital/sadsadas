# Order Management System

Microservices-based order management system with Spring Boot and event-driven architecture.

## 🚀 Quick Start

```bash
# Clone and start
git clone <repository-url>
cd sadsadas
docker-compose up --build -d
```

**Services:**
- Order API: http://localhost:8080
- Order Processor: http://localhost:8081

## 📝 API Usage

**Create Order:**
```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "550e8400-e29b-41d4-a716-446655440000",
    "totalAmount": 149.98,
    "orderItems": [
      {
        "productName": "Wireless Headphones",
        "quantity": 1,
        "unitPrice": 99.99
      }
    ]
  }'
```

**Health Check:**
```bash
curl http://localhost:8080/orders/health
```

## 📈 Technology Stack

- **Framework**: Spring Boot 4.0.0
- **Database**: PostgreSQL 16
- **Migration**: Flyway
- **Containerization**: Docker & Docker Compose  
- **Build Tool**: Maven
- **Java Version**: 17
- **Architecture**: Microservices with Event-Driven Communication

## ⚠️ Production Considerations

### Demo Shortcuts

This implementation prioritizes learning and simplicity over production readiness:

**Event Delivery**
- **Current**: Direct HTTP calls
- **Production**: Use **RabbitMQ/Kafka** + **Outbox Pattern** for reliable delivery

**Missing Production Features**
- Transactional event publishing (risk of data inconsistency)
- Retry logic and circuit breakers 
- Event ordering and idempotency
- Security (OAuth2, HTTPS)
- Monitoring and distributed tracing

### Production Architecture
```
Order API → Database + Outbox → Message Broker → Order Processor
```

**Key patterns to implement**: Outbox Pattern, Event Sourcing, CQRS, Saga Pattern

**Note**: This is an educational demo. Production systems need significantly more complexity for reliability, security, and scale.

---

**Happy Coding! 🚀**
