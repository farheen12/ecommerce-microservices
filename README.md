E-Commerce Microservices
A Spring Boot and Spring Cloud project demonstrating service discovery, API routing, and resilient service-to-service communication.
Architecture
- Order Service: Creates and retrieves orders using its own Postgres database.
- Inventory Service: Manages product availability using a separate Postgres database.
- Eureka: Enables services to register and discover each other.
- API Gateway: Provides a single entry point and routes requests to services.
- OpenFeign: Supports declarative HTTP calls between services.
- Resilience4J: Adds circuit breakers, retries, and rate limiting.
Each service owns its data and communicates through APIs.
Request flow
A client request reaches the API Gateway, which routes it to the Order Service. The Order Service persists the order and checks stock through the Inventory Service.
Eureka resolves service instances, while Resilience4J helps handle temporary failures and unavailable services.
Run locally
Start Postgres with a separate database for each service. Store credentials in local, git-ignored configuration files.
As components are added, start Eureka, the services, and the API Gateway. Use Spring Boot and Spring Cloud versions listed as compatible.
                         ┌─────────────────┐
                         │     Client      │
                         └────────┬────────┘
                                  │ HTTP request
                                  ▼
                         ┌─────────────────┐
                         │   API Gateway   │
                         └────────┬────────┘
                                  │ routes request
                                  ▼
┌──────────────────────┐   ┌──────┴──────────┐
│  Eureka Discovery    │◀──│  Order Service  │
│  registers services  │   └──────┬──────────┘
└──────────────────────┘          │
                          Feign + Resilience4J
                                  │ check stock
                                  ▼
                         ┌─────────────────┐
                         │Inventory Service│
                         └────────┬────────┘
                                  │
              ┌───────────────────┴──────────────────┐
              ▼                                      ▼
     ┌─────────────────┐                    ┌─────────────────┐
     │  Order Database │                    │Inventory Database│
     └─────────────────┘                    └─────────────────┘
