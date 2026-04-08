# Revastra — Smart Sustainable Clothing Ecosystem

![Version](https://img.shields.io/badge/version-1.0-brightgreen)
![Java](https://img.shields.io/badge/Java-17+-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![React](https://img.shields.io/badge/React-18+-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14+-336791)

Revastra is a microservice-based platform that unifies laundry, clothing donation, recycling, stitching, and upcycling into a single ecosystem. It promotes circular fashion while creating income opportunities for skilled workers, students, and homemakers.

---

## Table of Contents

- [Overview](#overview)
- [Problem Statement](#problem-statement)
- [Core Modules](#core-modules)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Team](#team)
- [Prerequisites](#prerequisites)
- [Installation and Setup](#installation-and-setup)
- [Running the Application](#running-the-application)
- [API Reference](#api-reference)
- [Database Schema](#database-schema)
- [Git Workflow](#git-workflow)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [Sprint Timeline](#sprint-timeline)
- [Evaluation Criteria](#evaluation-criteria)
- [Contact](#contact)

---

## Overview

**Program**: GlobalLogic Java Track TE 2.0  
**Sprint**: 3 April – 9 April 2026  
**Evaluation**: 10 April 2026  
**Team Size**: 4 members  
**Repository**: `gl-spark-revastra`

### Vision

Transform the clothing industry by building a sustainable, trustworthy, and economically inclusive ecosystem where laundry, donation, recycling, stitching, and upcycling are unified under one platform.

### Mission

Reduce textile waste through circular fashion while enabling skilled workers to earn income by providing quality clothing services through a verified, safe marketplace.

---

## Problem Statement

The current clothing services landscape has several unresolved gaps:

- **Textile waste**: Fast fashion generates significant waste with limited sustainable alternatives available to consumers.
- **Fragmented services**: No single trusted platform exists for laundry, tailoring, and recycling together.
- **Worker exploitation**: Skilled workers lack a dedicated platform to market and monetize their abilities.
- **Safety concerns**: No standardized verification process for home-visit service providers.
- **No sustainability incentives**: Users receive no tangible rewards for donating or recycling clothing.

---

## Core Modules

| Module | Description | Owner |
|--------|-------------|-------|
| Laundry Management | Washing, dry cleaning, ironing, pickup and delivery scheduling | Sachin |
| Donation & Recycling | Clothing donation intake, reward point calculation, recycling requests | Rakshita |
| Stitching & Alteration | Worker booking, minor fitting and alteration order management | Samridhi |
| Upcycle Marketplace | Skill registration, product listing, and worker earnings dashboard | Samridhi |
| Payment & Wallet | Online payment processing, wallet top-up, discount application | Rakshita |
| Reward System | Points earned on donation, redeemable against service orders | Rakshita |
| Worker Verification | Phone OTP verification, admin approval workflow, verified badge | Samridhi |
| Ratings & Reviews | Post-service ratings, written reviews, trust scoring | Tushar |
| Admin Dashboard | User management, worker approval, and order monitoring | Tushar |

---

## Technology Stack

### Backend

| Layer | Technology |
|-------|------------|
| Language | Java 17+ |
| Framework | Spring Boot 3.2.x |
| Architecture | Microservices with Spring Cloud |
| API Style | RESTful APIs |
| Auth | Spring Security with JWT (refresh token flow) |
| Password Encoding | BCrypt |
| API Gateway | Spring Cloud Gateway |
| Service Discovery | Netflix Eureka |
| Load Balancing | Client-side via Ribbon |

### Frontend

| Layer | Technology |
|-------|------------|
| Framework | React 18+ |
| State Management | React Hooks |
| HTTP Client | Axios |
| Styling | Tailwind CSS / CSS3 |

### Database & Persistence

| Layer | Technology |
|-------|------------|
| Database | PostgreSQL 14+ |
| ORM | JPA / Hibernate |
| Migrations | Flyway or Liquibase |

### Testing & Build

| Area | Technology |
|------|------------|
| Unit Testing | JUnit 5 |
| Mocking | Mockito |
| Integration Testing | Testcontainers (optional) |
| Coverage Target | Minimum 70% |
| Build Tool | Maven 3.8+ |
| Version Control | Git / GitHub |

---

## Architecture

### Microservices Flow

```
┌─────────────────────────────────────────────────┐
│                  User / Browser                  │
└─────────────────┬───────────────────────────────┘
                  │
                  ▼
        ┌─────────────────────┐
        │      API Gateway    │
        │   (Spring Cloud)    │
        │  Auth / Rate Limit  │
        └────────┬────────────┘
                 │
    ┌────────────┼────────────────────┐
    │            │                    │
    ▼            ▼                    ▼
┌──────────┐  ┌──────────┐     ┌──────────────┐
│   User   │  │ Laundry  │     │  Recycling   │
│ Service  │  │ Service  │     │   Service    │
└────┬─────┘  └────┬─────┘     └──────┬───────┘
     │             │                   │
     │     Service Registry (Eureka)   │
     │        (Dynamic Discovery)      │
     │             │                   │
     ▼             ▼                   ▼
┌──────────┐  ┌──────────┐     ┌──────────────┐
│ Upcycle  │  │  Order   │     │   Payment    │
│ Service  │  │ Service  │     │   Service    │
└──────────┘  └──────────┘     └──────────────┘
                   │
                   ▼
           ┌──────────────────┐
           │   PostgreSQL DB  │
           │  (Per Service)   │
           └──────────────────┘
```

### Service Registry

| Component | Description | Status |
|-----------|-------------|--------|
| API Gateway | Single entry point, routing, auth filter, rate limiting | Required |
| Service Registry | Eureka-based service registration and discovery | Required |
| User Service | Registration, login, JWT token issue and refresh | Required |
| Laundry Service | Booking, pricing, pickup and delivery scheduling | Required |
| Recycling Service | Donation intake, reward point calculation | Required |
| Upcycle Service | Worker listing, skill registration, marketplace | Required |
| Order Service | Order lifecycle management and status tracking | Required |
| Payment Service | Payment gateway integration, wallet management | Required |
| Notification Service | Email and SMS for booking, donation, verification | Optional |

### Request Lifecycle

```
User Login
  → Browse Services
  → Select and Book Service
  → API Gateway routes to Microservice
  → Worker Assignment
  → Payment Processing
  → Order Status Tracking
  → Service Completion
  → Rating Submitted and Reward Points Credited
```

---

## Team

| Name | Role | Backend | Frontend | GitHub |
|------|------|---------|----------|--------|
| Rakshita | Core Logic Lead | Recycling Service, Payment Service, Reward System | Donation UI, Wallet UI, Points Dashboard | @rakshitasuyal |
| Sachin | Order & Laundry Lead | Laundry Service, Order Service | Laundry Booking UI, Order Tracking UI | @vishwakarmasachin632 |
| Samridhi | Marketplace Lead | Upcycle Service, Worker Verification | Worker Listing, Stitching & Alteration UI | @Samriddhig19 |
| Tushar | Integration & UI Lead | User Service, API Gateway, Admin Endpoints | Main Dashboard, Navigation, Ratings UI | @tushargoyal11 |

---

## Prerequisites

Ensure the following are installed before setting up the project:

| Dependency | Version | Download |
|------------|---------|----------|
| Java | 17+ | [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17) |
| Maven | 3.8+ | [Apache Maven](https://maven.apache.org/download.cgi) |
| Node.js | 16+ | [Node.js](https://nodejs.org/) |
| Git | Any recent version | [Git](https://git-scm.com/) |
| PostgreSQL | 14+ | [PostgreSQL](https://www.postgresql.org/download/) |

Verify installations:

```bash
java -version     # Should show 17+
mvn -version      # Should show 3.8+
node -v           # Should show v16+
npm -v            # Should be present
git --version     # Should be present
```

---

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/your-org/gl-spark-revastra.git
cd gl-spark-revastra
```

### 2. Create the Database

```bash
psql -U postgres
```

```sql
CREATE DATABASE revastra;
CREATE USER revastra_user WITH PASSWORD 'secure_password';
ALTER ROLE revastra_user SET client_encoding TO 'utf8';
ALTER ROLE revastra_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE revastra_user SET timezone TO 'UTC';
GRANT ALL PRIVILEGES ON DATABASE revastra TO revastra_user;
\q
```

### 3. Configure Application Properties

Update `application.properties` in each service:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/revastra
spring.datasource.username=revastra_user
spring.datasource.password=secure_password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

# Eureka
eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true
eureka.client.service-url.defaultZone=http://localhost:8761/eureka

# Service
spring.application.name=your-service-name
server.port=8081
```

### 4. Build Backend

```bash
# Build all modules
mvn clean install -DskipTests=true

# Build a specific service
cd laundry-service
mvn clean package
```

### 5. Set Up Frontend

```bash
cd frontend
npm install
npm install axios react-router-dom
npm run build
```

---

## Running the Application

### Development Mode

Start each service in a separate terminal:

```bash
# 1. Service Registry (Eureka)
cd service-registry && mvn spring-boot:run

# 2. API Gateway
cd api-gateway && mvn spring-boot:run

# 3. User Service
cd user-service && mvn spring-boot:run

# 4. Laundry Service
cd laundry-service && mvn spring-boot:run

# 5. Recycling Service
cd recycling-service && mvn spring-boot:run

# 6. Upcycle Service
cd upcycle-service && mvn spring-boot:run

# 7. Order Service
cd order-service && mvn spring-boot:run

# 8. Payment Service
cd payment-service && mvn spring-boot:run

# 9. Frontend
cd frontend && npm start
```

### Docker (Future Enhancement)

```bash
docker-compose build
docker-compose up
```

### Access Points

| Service | URL |
|---------|-----|
| Frontend | http://localhost:3000 |
| API Gateway | http://localhost:8080 |
| Eureka Dashboard | http://localhost:8761 |

### Health Checks

```bash
curl http://localhost:8761/           # Eureka
curl http://localhost:8080/api/health # API Gateway
curl http://localhost:8081/api/users/health # User Service
```

---

## API Reference

### Authentication

```
POST   /api/users/register          Register a new user
POST   /api/users/login             Authenticate and receive JWT
POST   /api/users/refresh           Refresh JWT token
```

### Laundry

```
POST   /api/laundry/book            Book a laundry service
GET    /api/laundry/slots           Get available pickup slots
GET    /api/laundry/{id}            Get booking details
PUT    /api/laundry/{id}/cancel     Cancel a booking
```

### Donation & Recycling

```
POST   /api/recycling/donate        Submit a clothing donation
GET    /api/recycling/points        Get user reward points
GET    /api/recycling/history       Get donation history
```

### Workers & Upcycle

```
GET    /api/workers                 List all verified workers
GET    /api/workers/{id}            Get worker profile
POST   /api/workers/register        Worker self-registration
POST   /api/workers/{id}/verify     Verify worker via OTP
GET    /api/marketplace/products    List upcycled products
```

### Orders

```
POST   /api/orders                  Create a new order
GET    /api/orders/{id}             Get order details
GET    /api/orders                  List user orders
PUT    /api/orders/{id}/status      Update order status
```

### Payments

```
POST   /api/payment/pay             Process payment
GET    /api/payment/wallet          Get wallet balance
POST   /api/payment/wallet/topup    Add funds to wallet
GET    /api/payment/wallet/history  Transaction history
```

### Reviews

```
POST   /api/reviews                 Submit a review
GET    /api/reviews/order/{id}      Get reviews for an order
GET    /api/workers/{id}/ratings    Get worker rating summary
```

### Admin

```
GET    /api/admin/workers/pending        List pending worker approvals
PUT    /api/admin/workers/{id}/approve   Approve a worker
GET    /api/admin/orders                 Monitor all orders
GET    /api/admin/users                  List all users
```

---

## Database Schema

### User

```
id              PK
name
email           Unique
password_hash
phone
role            USER | WORKER | ADMIN
address
wallet_balance
created_at
updated_at
```

### Worker

```
id                   PK
user_id              FK → User
skills
experience_years
rating               0–5
badge_status
verification_status  PENDING | VERIFIED | REJECTED
phone_verified
created_at
updated_at
```

### Order

```
id             PK
user_id        FK → User
worker_id      FK → Worker
service_type   LAUNDRY | STITCHING | UPCYCLE
status         PENDING | CONFIRMED | IN_PROGRESS | COMPLETED | CANCELLED
total_amount
created_at
completed_at
```

### Payment

```
id               PK
order_id         FK → Order
user_id          FK → User
amount
status           PENDING | SUCCESS | FAILED | REFUNDED
payment_method   CARD | WALLET | UPI
transaction_id
created_at
```

### Reward

```
id               PK
user_id          FK → User
points_earned
source           DONATION | REFERRAL | PURCHASE
points_redeemed
balance
last_updated
```

### Donation

```
id           PK
user_id      FK → User
item_count
description
status       PENDING | ACCEPTED | COLLECTED
points_earned
created_at
```

### Review

```
id         PK
order_id   FK → Order
rating     1–5
comment
created_at
```

---

## Git Workflow

### Branching Strategy

| Branch | Purpose | Merge Authority |
|--------|---------|-----------------|
| `main` | Production-ready, stable code | Team Lead via PR only |
| `develop` | Integration branch for all features | Team Lead |
| `feature/<story-id>` | One branch per user story (e.g., `feature/US-001`) | Developer via PR |
| `hotfix/<issue>` | Critical bug fixes only | Team Lead |

### Commit Message Convention

Format: `type(scope): description`

```
feat(US-002): add laundry booking endpoint
fix(auth): resolve JWT expiry issue
test(US-003): add unit tests for recycling service
docs: update README with setup steps
chore: upgrade Spring Boot to 3.2.4
refactor: extract WorkerValidator class
```

### Daily Workflow

```bash
# 1. Create feature branch from develop
git checkout develop
git pull origin develop
git checkout -b feature/US-001

# 2. Develop and commit
git add .
git commit -m "feat(US-001): implement user registration"

# 3. Push and open a Pull Request
git push origin feature/US-001
# Open PR → Request review → Approved → Merge to develop

# 4. Clean up
git branch -d feature/US-001
git push origin --delete feature/US-001
```

### Rules

- Direct commits to `main` are not permitted.
- All changes must be submitted via Pull Requests.
- At least one team member must review and approve before merging.
- All CI checks and tests must pass before merge.
- Secrets, credentials, and API keys must never be committed.

---

## Testing

### Running Tests

```bash
# Run all tests
mvn test

# Run tests for a specific module
mvn test -f laundry-service/pom.xml

# Generate coverage report
mvn test jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

### Coverage Targets

| Level | Target |
|-------|--------|
| Minimum | 70% |
| Target | 85%+ |
| Core business logic | 100% |

### Example Unit Test

```java
@SpringBootTest
class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Test
    void testRegisterUserSuccess() {
        UserRegistrationRequest request = new UserRegistrationRequest(
            "user@example.com", "password123"
        );

        UserResponse response = userService.register(request);

        assertNotNull(response.getId());
        assertEquals("user@example.com", response.getEmail());
        verify(userRepository, times(1)).save(any());
    }
}
```

### Integration Tests

```bash
mvn test -Dgroups=integration
mvn test -Duse.testcontainers=true
```

---

## Project Structure

```
gl-spark-revastra/
├── service-registry/               # Eureka Service Registry
│   └── pom.xml
│
├── api-gateway/                    # Spring Cloud Gateway
│   └── pom.xml
│
├── user-service/                   # User Management
│   ├── src/main/java/com/revastra/user/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── entity/
│   │   └── dto/
│   └── pom.xml
│
├── laundry-service/                # Laundry Management
│   └── pom.xml
│
├── recycling-service/              # Donation & Recycling
│   └── pom.xml
│
├── upcycle-service/                # Upcycle Marketplace
│   └── pom.xml
│
├── order-service/                  # Order Lifecycle
│   └── pom.xml
│
├── payment-service/                # Payments & Wallet
│   └── pom.xml
│
├── frontend/                       # React Frontend
│   ├── src/
│   │   ├── components/
│   │   │   ├── Auth/
│   │   │   ├── Laundry/
│   │   │   ├── Donation/
│   │   │   ├── Worker/
│   │   │   └── Admin/
│   │   ├── services/api.js
│   │   ├── pages/
│   │   ├── styles/
│   │   ├── App.js
│   │   └── index.js
│   └── package.json
│
├── common/                         # Shared DTOs, exceptions, utilities
│   └── pom.xml
│
├── docs/
│   ├── API_DOCUMENTATION.md
│   ├── DATABASE_SCHEMA.md
│   ├── ARCHITECTURE.md
│   ├── USER_STORIES.md
│   └── SETUP_GUIDE.md
│
├── postman/
│   └── Revastra_API.postman_collection.json
│
├── pom.xml                         # Parent POM
├── docker-compose.yml
├── .gitignore
└── .github/
    └── workflows/
        └── ci.yml
```

---

## Contributing

1. Create a feature branch from `develop` using the naming convention `feature/US-XXX`.
2. Write unit tests before or alongside implementation (TDD approach).
3. Follow Java naming conventions and write self-documenting code with comments for complex logic.
4. Make small, atomic commits using the commit message format described above.
5. Open a Pull Request with a clear description and link to the related user story.
6. Address all review comments before requesting re-approval.
7. Do not force-push to branches under review.
8. Merge only after at least one approval and all CI checks have passed.

---

## Sprint Timeline

| Day | Date | Milestone |
|-----|------|-----------|
| 1 | 3 April | Project kickoff, PRD finalized, repo created, design slides |
| 2 | 4 April | Microservice scaffolding, database schema, API contracts |
| 3–4 | 5–6 April | Backend service implementation, endpoints coded and tested |
| 5–6 | 7–8 April | Frontend built and connected to backend via API Gateway |
| 7 | 9 April | End-to-end testing, bug fixes, code freeze, final push |
| Evaluation | 10 April | Live demo — all features functional |

**Code freeze**: 9 April 2026, 5:00 PM

---

## Evaluation Criteria

| Area | Weight | Expectation |
|------|--------|-------------|
| Working Code Demo | 25% | All features functional, no crashes during live demo |
| Architecture & Design | 20% | Clear microservice separation with API Gateway and Eureka |
| User Stories & PRD | 15% | 6+ stories with acceptance criteria and traceability |
| Testing (TDD / JUnit) | 15% | Test-first approach, 70%+ coverage, Mockito usage |
| Code Quality & Version Control | 10% | Clean commits, branching strategy, no committed secrets |
| Diagrams & Slides | 10% | All 7 diagram types complete and accurate |
| Team Collaboration | 5% | Equal commits, PR history, peer code reviews visible |

---

## Contact

| Name | Role | Email | GitHub |
|------|------|-------|--------|
| Rakshita | Core Logic Lead | rakshitasuyal900@gmail.com | @rakshitasuyal |
| Sachin | Order & Laundry Lead | vishwakarmasachin632@gmail.com | @vishwakarmasachin632 |
| Samridhi | Marketplace Lead | sinu.secu@gmail.com | @Samriddhig19 |
| Tushar | Integration & UI Lead | tgoyal2001@gmail.com | @tushargoyal11 |

### Documentation

- [API Documentation](./docs/API_DOCUMENTATION.md)
- [Database Schema](./docs/DATABASE_SCHEMA.md)
- [Architecture Guide](./docs/ARCHITECTURE.md)
- [User Stories](./docs/USER_STORIES.md)
- [Setup Guide](./docs/SETUP_GUIDE.md)

---

## Important Reminders

- All features must be functional on Evaluation Day (10 April 2026).
- Minimum 70% test coverage is required across all services.
- No direct commits to `main` — use feature branches and Pull Requests.
- Every team member must have visible Git contributions.
- Each module must be traceable to a user story.
- Database migrations must be automated and version-controlled.
- Sensitive data such as passwords and API keys must never be committed.
- Code must be peer-reviewed before merging to `develop`.
- Documentation must be updated alongside code changes.
- Live demo is expected on Evaluation Day — ensure laptops are charged and services run locally.

---

This project is developed as part of the GlobalLogic Java Track TE 2.0 Program.  
**Version**: 1.0 | **Status**: In Development | **Last Updated**: April 2026
