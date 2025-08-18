
# 🏗️ Microservices Project

This repository contains a **Spring Boot Microservices-based project** demonstrating service-to-service communication, centralized service discovery, API Gateway, and security with JWT.

## 📌 Architecture
                        +-------------------+
                        |   API Gateway     |
                        | (Spring Cloud)    |
                        +---------+---------+
                                  |
           -------------------------------------------------
           |                          |                    |
+-------------------+     +-------------------+  +-------------------+
|  Employee Service | --> |  Address Service  |  |  Product Service   |
|   (secured)       |     |  (called by       |  |  (standalone)     |
|                   |     |   Employee Svc)   |  |                   |
+-------------------+     +-------------------+  +-------------------+
           |
           v
   +-------------------+
   |  Eureka Server    |
   |  (Service Reg.)   |
   +-------------------+



## 🚀 Services

### 1️⃣ Employee Service

* Handles CRUD operations for employees.
* **Communicates with Address Service** via REST.
* Secured with **Spring Security + JWT**.
* Registered with **Eureka Server**.

Endpoints:

```
POST   /employees        -> Add new employee
GET    /employees/{id}   -> Get employee details
```

---

### 2️⃣ Address Service

* Provides employee addresses.
* Called **internally** by Employee Service.
* Registered with **Eureka Server**.

Endpoints:

```
GET /addresses/{employeeId} -> Get address for given employee

### 3️⃣ Product Service

* Manages products (CRUD + CSV Upload).
* Standalone service (not dependent on Employee/Address).
* Registered with **Eureka Server**.

Endpoints:

```
POST   /products        -> Add new product
GET    /products        -> List products
POST   /product/upload-csv -> Upload product CSV
```

---

### 4️⃣ Eureka Server

* Service discovery.
* All services register here.
* Provides service registry for dynamic lookup.

URL:
http://localhost:8761


### 5️⃣ API Gateway

* Acts as a **single entry point**.
* Routes requests to Employee, Address, and Product services.
* Handles security, authentication, and request forwarding.

Example Routes:
/employee/**  -> Employee Service
/address/**   -> Address Service
/product/**   -> Product Service
```

---

## 🔐 Security

* Implemented in **Employee Service** (and API Gateway if configured).
* JWT-based Authentication:

  * User logs in → Receives JWT token.
  * Token required in `Authorization: Bearer <token>` header.

---

## 🛠️ Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Cloud (Eureka, Gateway)**
* **Spring Security + JWT**
* **Hibernate + JPA**
* **PostgreSQL / MySQL**
* **Maven**
* **Postman** (for testing)

-- Access H2 Consoles:

Each service provides an H2 console for debugging:

http://localhost:8081/h2-console  (Employee)
http://localhost:8082/h2-console  (Address)
http://localhost:8083/h2-console  (Product)
---

## ⚙️ How to Run

1. Start **Eureka Server**:

   ```
   mvn spring-boot:run
   ```

   Visit → [http://localhost:8761](http://localhost:8761)

2. Start **API Gateway**.

3. Start services:

   * Employee Service (port `8081`)
   * Address Service (port `8082`)
   * Product Service (port `8083`)

4. Test via Postman:

   * Login → Get JWT.
   * Call secured endpoints with token.

---

## 📂 Project Structure

```
microservices-project/
│── employee-service/
│── address-service/
│── product-service/
│── eureka-server/
│── api-gateway/
└── README.md
```

