# 📚 Membership & Subscription Platform (formerly Library Management System)

A secure, full-stack **Subscription & Membership Management Platform** built with **Java Spring Boot**, **JWT Authentication**, and **MySQL**, featuring an interactive frontend. Designed to manage digital memberships, resource borrowing, fine processing, and platform analytics with role-based access controls.

🔗 **Live Demo:** [library-management-system-production-effd.up.railway.app/index.html](https://library-management-system-production-effd.up.railway.app/index.html)

> ⚠️ **Note:** The live deployment hosted on Railway uses trial credits, which are scheduled to expire in approximately **10 days**. If the live demo becomes unavailable, please follow the local setup instructions below.

---

## ✨ Features

### 🔐 Authentication & Role-Based Access Control (RBAC)
- **JWT (JSON Web Tokens):** Stateless, secure token-based authentication using `jjwt 0.12.3`.
- **Role Hierarchy:** Supports `MEMBER`, `LIBRARIAN`, and `ADMIN` roles.
- **Protected API Endpoints:** Restricts operations like adding books, viewing overall analytics, or managing user accounts based on JWT role claims.

### 👥 Users & Membership Management
- User registration and login flow integrated with JWT generation.
- Dynamic membership issuance and expiry tracking.
- Automatic borrowing eligibility verification based on active membership status.

### 📖 Resource & Inventory Management
- Physical asset/copy tracking with independent availability statuses.
- Asset condition reporting (Good, Damaged, Lost) with automated availability calculation.
- Specialized tracking for daily periodicals, newspapers, and magazines.

### 💳 Transactions & Automated Fines
- Real-time issuance and return flows guarded by authorization checks.
- Automatic fine assessment upon returning damaged or lost items (₹200 for damaged, ₹500 for lost).
- Fine payment tracking and status updates across user accounts.

### 📊 Admin Analytics Dashboard
- High-level platform stats: Total Users, Active Memberships, Total Transactions, and Collected Fines.
- Global fine management and full user management capabilities.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 21, Spring Boot 3.5+ |
| Security | JWT (io.jsonwebtoken:jjwt 0.12.3) |
| Database | MySQL 8+ |
| ORM | Spring Data JPA + Hibernate |
| Frontend | HTML5, CSS3, Vanilla JavaScript (Fetch API + LocalStorage) |
| Build Tool | Maven |
| Deployment | Railway |
| Version Control | Git + GitHub |

---

## 🗄️ Database Design

Six interconnected entities with proper relational design:

```text
Book (1) ────── (many) BookCopy
User (1) ────── (many) Transaction
BookCopy (1) ── (many) Transaction
Transaction (1) ── (1) Fine
User (1) ────── (many) Fine
Periodical (standalone)
---

Key design decisions:
-JWT Token Claims: Role and identity context injected into requests via interceptors/headers to enforce controller-level security.
-Book vs BookCopy separation: Titles exist once; physical copies are tracked individually.
-Calculated availability: Available copy count computed live via Java Streams, never stored as a mutable field.
-Auto-fine generation: Fines created automatically during returns when condition is marked DAMAGED or LOST.
```
---


## 🚀 API Endpoints

### Books
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/books` | Get all books |
| POST | `/books` | Add a new book |
| GET | `/books/{id}` | Get book by ID |
| POST | `/books/{bookId}/copies` | Add a copy to a book |

### Book Copies
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/book-copies/book/{bookId}` | Get all copies of a book |
| GET | `/book-copies/book/{bookId}/available-count` | Count available copies |
| PUT | `/book-copies/{copyId}/mark-damaged` | Mark a copy as damaged |

### Users
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/users` | Get all users |
| POST | `/users` | Register a new user |
| GET | `/users/{id}` | Get user by ID |
| GET | `/users/{id}/can-borrow` | Check borrowing eligibility |
| PUT | `/users/{id}/grant-membership` | Grant membership |

### Transactions
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/transactions` | Get all transactions |
| POST | `/transactions/issue` | Issue a book |
| PUT | `/transactions/return/{id}` | Return a book |
| GET | `/transactions/user/{userId}` | Get user's transactions |

### Fines
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/fines` | Get all fines |
| GET | `/fines/user/{userId}` | Get fines for a user |
| GET | `/fines/unpaid` | Get all unpaid fines |
| PUT | `/fines/{fineId}/pay` | Mark fine as paid |

### Periodicals
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/periodicals` | Get all periodicals |
| POST | `/periodicals` | Add a periodical |
| GET | `/periodicals/today` | Get today's periodicals |
| GET | `/periodicals/today/newspapers` | Get today's newspapers |
| GET | `/periodicals/today/magazines` | Get today's magazines |
| PUT | `/periodicals/{id}/mark-in-use` | Mark as in use |
| PUT | `/periodicals/{id}/mark-returned` | Mark as returned |

---

## ⚙️ Running Locally

### Prerequisites
- Java 21+
- MySQL 8+
- Maven

### Steps

1. **Clone the repository**
```bash
git clone https://github.com/mehakar09/library-management-system.git
cd library-management-system
```

2. **Create the database**
```sql
CREATE DATABASE library_db;
```

3. **Configure application.properties**

Edit `src/main/resources/application.properties`:
```properties
spring.application.name=library-management
spring.datasource.url=${SPRING_DATASOURCE_URL:jdbc:mysql://localhost:3306/library_db}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME:root}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD:your_password}
spring.jpa.hibernate.ddl-auto=${SPRING_JPA_HIBERNATE_DDL_AUTO:update}
spring.jpa.show-sql=true

# JWT Configuration (Provide a secret key of at least 32 characters)
jwt.secret=${JWT_SECRET:your-super-secret-key-that-is-at-least-32-characters-long}
jwt.expiration=86400000
```

4. **Run the application**
```bash
./mvnw spring-boot:run
```

5. **Open the frontend**

Navigate to: `http://localhost:8080/index.html`

---

## 💡 Key Technical Decisions & Learnings

-JWT Stateless Security: Managed authentication token generation and verification using io.jsonwebtoken, storing tokens in browser localStorage and passing them via authorization headers/request attributes.

-Reserved SQL keyword conflict: Renamed reserved keyword condition to bookCondition to avoid MySQL schema initialization errors.

-Circular JSON serialization: Prevented infinite recursion loops in bidirectional JPA relations using @JsonIgnoreProperties.

-CORS & Static Serving: Served the frontend directly from Spring Boot's static assets directory to simplify request handling and avoid cross-origin header complications.

---

## 👩‍💻 Author

**Mehak Arora**
Third Year — Mechanical and Automation Engineering, IGDTUW
[GitHub](https://github.com/mehakar09)
