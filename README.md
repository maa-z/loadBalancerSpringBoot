# 🚚 Dispatch Planning System

A Spring Boot backend that manages **delivery orders** and **vehicles**, and generates an optimized **dispatch plan**.  
Orders are assigned to vehicles based on **priority**, **vehicle capacity**, and **minimum travel distance** (calculated using the Haversine formula).

---

## 📌 Features
- REST-compliant APIs (no UI, testable via Postman).
- PostgreSQL for persistence.
- Orders with **priority**: HIGH → MEDIUM → LOW.
- Vehicle assignment based on **capacity** and **shortest distance**.
- Robust **exception handling**.
- Optimized **dispatch planning algorithm**.
- JUnit-based test coverage (TDD-ready).

---

## ⚡ Tech Stack
- Java 17
- Spring Boot 3+
- PostgreSQL
- Maven
- Lombok
- ModelMapper

---

## 🛠️ Setup

### 1️⃣ Clone Repository
```bash


# database setup
CREATE DATABASE dispatch_db;


spring.datasource.url=jdbc:postgresql://localhost:5432/dispatch_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect



############### RUN PROJECT
mvn clean install
mvn spring-boot:run




API Endpoints
1. Add Orders

POST /api/dispatch/orders

Request:
[
  {
    "orderId": "ORD001",
    "latitude": 12.9716,
    "longitude": 77.5946,
    "address": "MG Road, Bangalore, Karnataka, India",
    "packageWeight": 10,
    "priority": "HIGH"
  },
  {
    "orderId": "ORD002",
    "latitude": 13.0827,
    "longitude": 80.2707,
    "address": "Anna Salai, Chennai, Tamil Nadu, India",
    "packageWeight": 20,
    "priority": "MEDIUM"
  }
]

Response:
{
  "message": "Delivery orders accepted.",
  "status": "success"
}



/api/dispatch/vehicles

Request:
[
  {
    "vehicleId": "VEH001",
    "capacity": 100,
    "currentLatitude": 12.9716,
    "currentLongitude": 77.6413,
    "currentAddress": "Indiranagar, Bangalore, Karnataka, India"
  },
  {
    "vehicleId": "VEH002",
    "capacity": 150,
    "currentLatitude": 13.0674,
    "currentLongitude": 80.2376,
    "currentAddress": "T Nagar, Chennai, Tamil Nadu, India"
  }
]


Response:
{
  "message": "Vehicle details accepted.",
  "status": "success"
}


GET /api/dispatch/plan

Response:
{
  "dispatchPlan": [
    {
      "vehicleId": "VEH001",
      "totalLoad": 10,
      "totalDistance": "5.0 km",
      "assignedOrders": [
        {
          "orderId": "ORD001",
          "latitude": 12.9716,
          "longitude": 77.5946,
          "address": "MG Road, Bangalore, Karnataka, India",
          "packageWeight": 10,
          "priority": "HIGH"
        }
      ]
    },
    {
      "vehicleId": "VEH002",
      "totalLoad": 20,
      "totalDistance": "6.0 km",
      "assignedOrders": [
        {
          "orderId": "ORD002",
          "latitude": 13.0827,
          "longitude": 80.2707,
          "address": "Anna Salai, Chennai, Tamil Nadu, India",
          "packageWeight": 20,
          "priority": "MEDIUM"
        }
      ]
    }
  ]
}


git clone https://github.com/your-repo/dispatch-planner.git
cd dispatch-planner
