# orm-learn

![Java](https://img.shields.io/badge/Java-17-orange?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen?logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.6+-red?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

## 📖 Project Overview

**orm-learn** is a beginner-friendly Spring Boot project that demonstrates how to use **Spring Data JPA** with **Hibernate** and **MySQL** to perform database operations in a clean, layered architecture.

It covers:
- Entity mapping with JPA annotations
- Repository pattern using `JpaRepository`
- Service layer with `@Transactional`
- Logging with SLF4J
- Hibernate SQL query logging

---

## 🛠️ Technologies Used

| Technology        | Version  | Purpose                             |
|-------------------|----------|-------------------------------------|
| Java              | 17       | Programming language                |
| Spring Boot       | 3.2.5    | Application framework               |
| Spring Data JPA   | (managed)| Database abstraction layer          |
| Hibernate         | (managed)| ORM (Object Relational Mapping)     |
| MySQL             | 8.0      | Relational database                 |
| Maven             | 3.6+     | Build and dependency management     |
| Spring DevTools   | (managed)| Hot reload during development       |
| SLF4J + Logback   | (managed)| Logging framework                   |

---

## 📁 Project Structure

```
orm-learn/
│
├── src/
│   ├── main/
│   │   ├── java/com/cognizant/ormlearn/
│   │   │   ├── OrmLearnApplication.java      ← Entry point
│   │   │   ├── model/
│   │   │   │   └── Country.java              ← JPA Entity
│   │   │   ├── repository/
│   │   │   │   └── CountryRepository.java    ← Data Access Layer
│   │   │   └── service/
│   │   │       └── CountryService.java       ← Business Logic Layer
│   │   └── resources/
│   │       └── application.properties        ← App configuration
│   └── test/
│       └── java/com/cognizant/ormlearn/
│           └── OrmLearnApplicationTests.java ← Context load test
│
├── database.sql                              ← DB setup script
├── pom.xml                                   ← Maven configuration
└── README.md                                 ← Project documentation
```

---

## 🗄️ Database Setup

### Prerequisites
- MySQL Server 8.0 installed and running
- MySQL client or MySQL Workbench

### Steps

**1. Open MySQL client:**
```bash
mysql -u root -p
```

**2. Run the database setup script:**
```bash
mysql -u root -p < database.sql
```

Or paste the contents of `database.sql` manually in MySQL Workbench.

**3. Verify the setup:**
```sql
USE ormlearn;
SELECT * FROM country;
```

Expected output:
```
+------+--------------------------+
| code | name                     |
+------+--------------------------+
| AU   | Australia                |
| CA   | Canada                   |
| GB   | United Kingdom           |
| IN   | India                    |
| US   | United States of America |
+------+--------------------------+
```

---

## ▶️ How to Run

### Prerequisites
- Java 17 installed
- Maven 3.6+ installed
- MySQL running with `ormlearn` database set up

### Steps

**1. Clone the repository:**
```bash
git clone https://github.com/your-username/orm-learn.git
cd orm-learn
```

**2. Update database credentials (if needed):**

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=your_password
```

**3. Build the project:**
```bash
mvn clean package
```

**4. Run the application:**
```bash
mvn spring-boot:run
```

Or run the JAR directly:
```bash
java -jar target/orm-learn-0.0.1-SNAPSHOT.jar
```

---

## 📸 Screenshots

> *(Add screenshots of your IDE, console output, or MySQL Workbench here)*

| Console Output | MySQL Workbench |
|---------------|----------------|
| ![console](#) | ![db](#)       |

---

## ✅ Expected Output

When the application runs successfully, you should see output like this in the console:

```
Inside main - Spring Boot started successfully
Start
countries=[Country{code='AU', name='Australia'}, Country{code='CA', name='Canada'}, Country{code='GB', name='United Kingdom'}, Country{code='IN', name='India'}, Country{code='US', name='United States of America'}]
End
```

Hibernate SQL logs will also appear showing the underlying query:
```sql
select c1_0.code, c1_0.name from country c1_0
```

---

## 🏗️ Architecture

```
OrmLearnApplication (Entry Point)
        │
        ▼
CountryService (@Service)
        │  @Transactional
        ▼
CountryRepository (@Repository)
        │  extends JpaRepository
        ▼
MySQL Database (ormlearn)
        │
        └── country table
```

---

## 🔮 Future Improvements

- [ ] Add REST API endpoints using `@RestController`
- [ ] Add more entities (e.g., `Employee`, `Department`)
- [ ] Implement custom queries with `@Query`
- [ ] Add pagination and sorting
- [ ] Write unit tests with Mockito
- [ ] Add Spring Boot Actuator for health checks
- [ ] Containerize with Docker and Docker Compose
- [ ] Add Swagger/OpenAPI documentation

---

## 📄 License

This project is licensed under the MIT License.

---

## 👤 Author

Built as a learning exercise for **Spring Data JPA and Hibernate** at Cognizant.
