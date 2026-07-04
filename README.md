# 📚 Library Management System

A full-stack Library Management System built with **Java Spring Boot** and **MySQL**, featuring a clean HTML/CSS/JS frontend. Designed to manage books, users, transactions, fines, and periodicals for a public library.

🔗 **Live Demo:** [library-management-system-production-effd.up.railway.app/index.html](https://library-management-system-production-effd.up.railway.app/index.html)

---

## ✨ Features

### Books & Copies
- Add books and manage multiple physical copies per title
- Track availability of each copy independently
- Mark copies as damaged or lost
- Real-time available copy count (calculated, never stored)

### Users & Membership
- Register library members
- Grant/revoke membership with expiry dates
- Only members with active membership can borrow books
- Non-members can read in-library without restrictions

### Transactions
- Issue books to members (with membership and availability checks)
- Return books with condition reporting (Good/Damaged/Lost)
- Full transaction history with status tracking (ISSUED → RETURNED/DAMAGED/LOST)
- Auto-recorded issue and return dates

### Fines
- Automatically generated when a book is returned damaged or lost
- ₹200 for damaged books, ₹500 for lost books
- Track paid/unpaid status
- View all unpaid fines across the system

### Periodicals
- Manage newspapers and magazines separately from books
- Track today's available periodicals by language and type
- In-library use tracking (mark in-use/returned without full transaction)
- No membership required to read periodicals

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 21, Spring Boot 4.1 |
| Database | MySQL 9.7 |
| ORM | Spring Data JPA + Hibernate |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Build Tool | Maven |
| Deployment | Railway |
| Version Control | Git + GitHub |

---

## 🗄️ Database Design

Six interconnected entities with proper relational design:
Book (1) ──── (many) BookCopy
User (1) ──── (many) Transaction
BookCopy (1) ── (many) Transaction
Transaction (1) ─ (1) Fine
User (1) ──── (many) Fine
Periodical (standalone)

Key design decisions:
- **Book vs BookCopy separation** — titles exist once, physical copies tracked individually
- **Calculated availability** — available copy count computed live via Java Streams, never stored as a separate field
- **Auto-fine generation** — fines created automatically in the return flow when condition is DAMAGED or LOST
- **Membership enforcement** — service layer rejects book issuance for non-members before any DB operation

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
spring.datasource.url=${SPRING_DATASOURCE_URL:jdbc:mysql://localhost:3306/library_db}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME:root}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD:your_password}
spring.jpa.hibernate.ddl-auto=update
```

4. **Run the application**
```bash
./mvnw spring-boot:run
```

5. **Open the frontend**

Navigate to: `http://localhost:8080/index.html`

---

## 💡 Key Technical Decisions & Learnings

- **Reserved SQL keyword conflict** — `condition` is a reserved MySQL keyword; renamed to `bookCondition` after debugging a schema creation failure
- **Circular JSON serialization** — solved bidirectional JPA relationship infinite loop using `@JsonIgnoreProperties`
- **Package case sensitivity** — Java package declarations must exactly match folder names on disk; inconsistent casing caused compilation failures
- **CORS resolution** — served frontend from Spring Boot's `static` folder to avoid cross-origin issues entirely
- **ORM cascade behavior** — used `CascadeType.ALL` for parent-child relationships to maintain referential integrity

---

## 👩‍💻 Author

**Mehak Arora**
Third Year — Mechanical and Automation Engineering, IGDTUW
[GitHub](https://github.com/mehakar09)
