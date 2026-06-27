# Spring Data JPA Demo 🚀

A complete Spring Boot project demonstrating the differences between **JPA**, **Hibernate**, and **Spring Data JPA** using a practical Employee Management System.

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Technologies Used](#technologies-used)
- [JPA vs Hibernate vs Spring Data JPA](#jpa-vs-hibernate-vs-spring-data-jpa)
- [Folder Structure](#folder-structure)
- [How to Run](#how-to-run)
- [Database Setup](#database-setup)
- [API Endpoints](#api-endpoints)
- [Sample Requests & Responses](#sample-requests--responses)
- [Key Learnings](#key-learnings)

---

## 📖 Project Overview

This project implements a full **Employee Management REST API** with:
- Complete CRUD operations (Create, Read, Update, Delete)
- Custom query methods using Spring Data JPA
- Layered architecture (Controller → Service → Repository → Entity)
- Global exception handling
- Request validation
- Consistent API response structure

---

## 🛠 Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Programming Language |
| Spring Boot | 3.2.0 | Application Framework |
| Spring Data JPA | Included | Data Access Abstraction |
| Hibernate | Included | JPA Implementation (ORM) |
| MySQL | 8.0+ | Database |
| Lombok | Latest | Boilerplate Reduction |
| Maven | 3.8+ | Build Tool |

---

## 🔍 JPA vs Hibernate vs Spring Data JPA

### What is JPA? (Java Persistence API)

JPA is a **specification** (JSR 338), not an implementation. It defines:
- How to map Java objects to database tables (`@Entity`, `@Table`, `@Column`)
- How to perform CRUD operations (`EntityManager`)
- How to write queries (`JPQL - Java Persistence Query Language`)
- Transaction management contracts

> **Think of JPA as an interface** — it defines *what* should happen, not *how*.

```java
// JPA Annotations (specification defines these)
@Entity                        // This class maps to a DB table
@Table(name = "employees")     // Specify the table name
public class Employee {
    @Id                        // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;
}
```

---

### What is Hibernate?

Hibernate is the most popular **JPA implementation**. It:
- Reads JPA annotations and generates SQL
- Manages database connections and connection pooling
- Implements caching (L1 and L2)
- Handles object lifecycle (Transient → Persistent → Detached → Removed)

> **Hibernate is one of several JPA implementations** (others: EclipseLink, OpenJPA).

#### Raw Hibernate Code (before Spring Data JPA):

```java
// VERBOSE - 15+ lines just to save one record!
public Integer addEmployee(Employee employee) {
    Session session = factory.openSession();
    Transaction tx = null;
    Integer employeeID = null;

    try {
        tx = session.beginTransaction();
        employeeID = (Integer) session.save(employee);  // Save to DB
        tx.commit();                                     // Commit transaction

    } catch (HibernateException e) {
        if (tx != null) tx.rollback();                  // Manual rollback!
        e.printStackTrace();

    } finally {
        session.close();                                 // Must manually close!
    }
    return employeeID;
}
```

**Problems with raw Hibernate:**
- Session must be manually opened and closed
- Transactions must be manually started, committed, and rolled back
- Easy to forget `session.close()` → connection leaks
- Same boilerplate repeated in every DAO method

---

### What is Spring Data JPA?

Spring Data JPA is an **abstraction layer** on top of JPA/Hibernate. It:
- Eliminates boilerplate DAO code
- Manages transactions automatically via `@Transactional`
- Generates queries from method names
- Provides ready-to-use CRUD operations via `JpaRepository`

> **Spring Data JPA doesn't implement JPA itself** — it uses Hibernate underneath and just makes it much easier to use.

#### Spring Data JPA Code (this project):

```java
// Repository - just extend JpaRepository. No implementation needed!
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByDepartment(String department);       // Auto SQL generated!
    List<Employee> findBySalaryGreaterThan(Double salary);    // Auto SQL generated!
}

// Service - 1-2 lines instead of 15+
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional        // Spring handles begin/commit/rollback automatically
    public EmployeeDTO addEmployee(EmployeeDTO dto) {
        Employee employee = mapToEntity(dto);
        Employee saved = employeeRepository.save(employee);   // That's it!
        return mapToDTO(saved);
    }
}
```

---

### How They Work Together

```
Your Code (Service Layer)
        │
        ▼
Spring Data JPA         ← Abstraction layer (reduces boilerplate)
  (JpaRepository)         Manages transactions, sessions, exceptions
        │
        ▼
   JPA (Specification)  ← Defines the contract (@Entity, @Id, JPQL)
        │
        ▼
    Hibernate           ← Implements JPA, generates SQL, manages connections
        │
        ▼
    MySQL Database      ← Stores and retrieves data
```

---

### Comparison Table

| Feature | Raw Hibernate | Spring Data JPA |
|---------|--------------|-----------------|
| Lines to save() | ~15 lines | 1 line |
| Transaction management | Manual | `@Transactional` |
| Session management | Manual open/close | Automatic |
| Rollback on exception | Manual in catch | Automatic |
| Custom queries | HQL strings | Method names or `@Query` |
| Null safety | Returns null | Returns `Optional<T>` |
| Code duplication | High (every DAO) | None (inherited) |
| Exception handling | HibernateException | Spring DataAccessException |

---

## 📁 Folder Structure

```
spring-data-jpa-demo/
├── pom.xml                                     # Maven dependencies
├── postman-collection.json                     # Postman API tests
├── README.md
└── src/
    ├── main/
    │   ├── java/com/example/springdatajpademo/
    │   │   ├── SpringDataJpaDemoApplication.java    # Entry point
    │   │   ├── controller/
    │   │   │   └── EmployeeController.java          # REST endpoints
    │   │   ├── service/
    │   │   │   ├── EmployeeService.java             # Interface
    │   │   │   └── EmployeeServiceImpl.java         # Implementation
    │   │   ├── repository/
    │   │   │   └── EmployeeRepository.java          # Spring Data JPA repo
    │   │   ├── entity/
    │   │   │   └── Employee.java                    # JPA Entity
    │   │   ├── dto/
    │   │   │   ├── EmployeeDTO.java                 # Data Transfer Object
    │   │   │   └── ApiResponse.java                 # Consistent response
    │   │   ├── exception/
    │   │   │   ├── EmployeeNotFoundException.java
    │   │   │   ├── DuplicateEmailException.java
    │   │   │   └── GlobalExceptionHandler.java
    │   │   └── config/
    │   │       └── HibernateComparisonDemo.java     # Educational comparison
    │   └── resources/
    │       ├── application.properties               # App configuration
    │       ├── db-setup.sql                         # Database creation
    │       └── sample-data.sql                      # Test data
    └── test/
        └── java/com/example/springdatajpademo/
            └── SpringDataJpaDemoApplicationTests.java
```

---

## 🚀 How to Run

### Prerequisites

- Java 21 (or 17)
- Maven 3.8+
- MySQL 8.0+
- IntelliJ IDEA (recommended)

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/spring-data-jpa-demo.git
cd spring-data-jpa-demo
```

**2. Set up the database** (see [Database Setup](#database-setup))

**3. Configure application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD_HERE
```

**4. Run the application**
```bash
# Using Maven
mvn spring-boot:run

# Or build and run the JAR
mvn clean package
java -jar target/spring-data-jpa-demo-1.0.0.jar
```

**5. Application starts at:** `http://localhost:8080`

**6. Import Postman Collection:** Import `postman-collection.json` into Postman to test all endpoints.

---

## 🗄 Database Setup

**Option A: Using the setup script**
```bash
mysql -u root -p < src/main/resources/db-setup.sql
```

**Option B: Manual setup**
```sql
CREATE DATABASE employee_db CHARACTER SET utf8mb4;
CREATE USER 'jpa_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON employee_db.* TO 'jpa_user'@'localhost';
FLUSH PRIVILEGES;
```

**Load sample data** (after application starts):
```bash
mysql -u root -p employee_db < src/main/resources/sample-data.sql
```

> Hibernate auto-creates the `employees` table on first run when `ddl-auto=update`.

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/employees` | Create a new employee |
| `GET` | `/employees` | Get all employees |
| `GET` | `/employees/{id}` | Get employee by ID |
| `PUT` | `/employees/{id}` | Update employee |
| `DELETE` | `/employees/{id}` | Delete employee |
| `GET` | `/employees/department/{dept}` | Get by department |
| `GET` | `/employees/highsalary/{salary}` | Get by salary threshold |

---

## 📝 Sample Requests & Responses

### Create Employee
```http
POST /employees
Content-Type: application/json

{
  "name": "Alice Johnson",
  "email": "alice@example.com",
  "department": "Engineering",
  "salary": 90000.00
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "Employee created successfully",
  "data": {
    "id": 1,
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "department": "Engineering",
    "salary": 90000.00
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

### Get Employees by Department
```http
GET /employees/department/Engineering
```

### Get High Salary Employees
```http
GET /employees/highsalary/80000
```

### Validation Error (400 Bad Request)
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "email": "Email must be a valid email address",
    "salary": "Salary must be a positive value"
  }
}
```

---

## 🎓 Key Learnings

### 1. JPA is a specification, not an implementation
JPA defines the rules. Hibernate follows them. Spring Data JPA makes using Hibernate effortless.

### 2. Spring Data JPA's query derivation is powerful
```java
// No SQL needed! Spring Data JPA generates it from the method name:
List<Employee> findByDepartment(String department);
// SQL: SELECT * FROM employees WHERE department = ?

List<Employee> findBySalaryGreaterThan(Double salary);
// SQL: SELECT * FROM employees WHERE salary > ?

List<Employee> findByDepartmentAndSalaryGreaterThan(String dept, Double salary);
// SQL: SELECT * FROM employees WHERE department = ? AND salary > ?
```

### 3. @Transactional eliminates manual transaction management
Spring begins the transaction before the method, commits on success, and rolls back on `RuntimeException` — all automatically.

### 4. Constructor injection over field injection
```java
// Prefer this (constructor injection)
private final EmployeeRepository repository;

public EmployeeServiceImpl(EmployeeRepository repository) {
    this.repository = repository;  // Explicit, testable, immutable
}

// Avoid this (field injection)
@Autowired
private EmployeeRepository repository;  // Hidden dependency
```

### 5. DTOs protect your domain model
Never expose JPA entities directly in your API — use DTOs to control what data is exposed and received.

---

## 🔗 References

- [Spring Data JPA Docs](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Hibernate ORM Docs](https://hibernate.org/orm/documentation/)
- [JPA Specification (JSR 338)](https://jakarta.ee/specifications/persistence/)
- [DZone: JPA vs Hibernate vs Spring Data JPA](https://dzone.com/articles/what-is-the-difference-between-hibernate-and-sprin-1)

---

*Built with ❤️ to demonstrate JPA, Hibernate, and Spring Data JPA differences.*
