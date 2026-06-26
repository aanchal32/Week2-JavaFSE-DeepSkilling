# Exercise 4: Creating and Configuring a Maven Project

## Objective

Create a well-structured Maven project for the Library Management application and add the full set of Spring dependencies required for a production-grade Spring web application:  
**Spring Context**, **Spring AOP**, and **Spring WebMVC**.  
Also configure the **Maven Compiler Plugin** to target Java 1.8.

---

## Technologies Used

| Technology         | Version |
|--------------------|---------|
| Java               | 1.8+    |
| Spring Context     | 5.3.23  |
| Spring AOP         | 5.3.23  |
| Spring WebMVC      | 5.3.23  |
| Javax Servlet API  | 4.0.1   |
| Maven              | 3.6+    |

---

## Project Structure

```
Exercise_4_Creating_and_Configuring_a_Maven_Project/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── library/
│       │           ├── LibraryManagementApplication.java
│       │           ├── repository/
│       │           │   └── BookRepository.java
│       │           └── service/
│       │               └── BookService.java
│       └── resources/
│           └── applicationContext.xml
│
├── pom.xml          ← Spring Context + AOP + WebMVC + Compiler Plugin
├── README.md
└── .gitignore
```

---

## pom.xml Highlights

### Dependencies Added

| Dependency            | Purpose                                              |
|-----------------------|------------------------------------------------------|
| `spring-context`      | Core IoC container and ApplicationContext            |
| `spring-aop`          | Aspect-Oriented Programming support                  |
| `spring-webmvc`       | Full MVC web framework (includes `spring-web`)       |
| `javax.servlet-api`   | Required to compile MVC code (provided by container) |

### Maven Compiler Plugin

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>3.11.0</version>
    <configuration>
        <source>1.8</source>
        <target>1.8</target>
    </configuration>
</plugin>
```

---

## How to Run

### Prerequisites
- JDK 1.8 or higher
- Maven 3.6+

### Steps

1. Navigate to the exercise directory:
   ```bash
   cd Exercise_4_Creating_and_Configuring_a_Maven_Project
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.library.LibraryManagementApplication"
   ```

---

## Expected Output

```
Loading Spring Application Context...
Spring Context loaded successfully.
Book Service is working.
Book Repository is working.
Spring Context closed.
```

---

## Key Concepts Demonstrated

- Professional `pom.xml` structure with comments and property-driven versions
- Adding `spring-context`, `spring-aop`, and `spring-webmvc` dependencies
- Configuring the **Maven Compiler Plugin** for Java 1.8
- Setter Injection via XML configuration
