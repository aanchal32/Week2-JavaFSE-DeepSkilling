# Exercise 2: Implementing Dependency Injection

## Objective

Extend the Library Management application from Exercise 1 to demonstrate **Dependency Injection (DI)** using Spring's Inversion of Control (IoC) container.  
`BookRepository` is injected into `BookService` through **Setter Injection** configured entirely in XML.

---

## Technologies Used

| Technology        | Version |
|-------------------|---------|
| Java              | 1.8+    |
| Spring Core       | 5.3.23  |
| Spring Context    | 5.3.23  |
| Spring Beans      | 5.3.23  |
| Maven             | 3.6+    |

---

## Project Structure

```
Exercise_2_Implementing_Dependency_Injection/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── library/
│       │           ├── LibraryManagementApplication.java   ← Main class
│       │           ├── repository/
│       │           │   └── BookRepository.java
│       │           └── service/
│       │               └── BookService.java                ← Has setter for DI
│       └── resources/
│           └── applicationContext.xml                      ← Wires DI via <property>
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## Dependency Injection Explained

### XML Configuration (`applicationContext.xml`)

```xml
<bean id="bookService" class="com.library.service.BookService">
    <property name="bookRepository" ref="bookRepository"/>
</bean>
```

- `<property name="bookRepository">` maps to the setter `setBookRepository(...)` in `BookService`.
- `ref="bookRepository"` tells Spring to inject the `bookRepository` bean defined above.

### BookService Setter

```java
public void setBookRepository(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
}
```

Spring calls this automatically after instantiation.

---

## How to Run

### Prerequisites
- JDK 1.8 or higher installed
- Maven 3.6+ installed

### Steps

1. Navigate to the exercise directory:
   ```bash
   cd Exercise_2_Implementing_Dependency_Injection
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.library.LibraryManagementApplication"
   ```

   Or run `LibraryManagementApplication.java` directly from your IDE.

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

- **Setter Injection** via `<property>` element in XML
- **IoC Container** managing bean lifecycle and wiring
- **Separation of concerns** between service and repository layers
