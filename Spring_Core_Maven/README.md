# Spring Core Maven — Library Management Exercises

A collection of independent Maven projects demonstrating core **Spring Framework** concepts using **XML-based configuration**.  
Each exercise is self-contained and can be built and run individually.

---

## Repository Structure

```
Spring_Core_Maven/
│
├── Exercise_1_Configuring_a_Basic_Spring_Application/
│   └── LibraryManagement Maven Project
│
├── Exercise_2_Implementing_Dependency_Injection/
│   └── LibraryManagement Maven Project
│
├── Exercise_4_Creating_and_Configuring_a_Maven_Project/
│   └── LibraryManagement Maven Project
│
└── README.md  ← You are here
```

---

## Exercises at a Glance

### Exercise 1 — Configuring a Basic Spring Application

**Goal:** Set up a Spring Maven project and configure beans using `applicationContext.xml`.

- Creates `BookRepository` and `BookService` as Spring beans
- Loads the `ClassPathXmlApplicationContext`
- Retrieves the `BookService` bean and calls `displayService()`

**Expected Output:**
```
Loading Spring Application Context...
Spring Context loaded successfully.
Book Service is working.
Spring Context closed.
```

---

### Exercise 2 — Implementing Dependency Injection

**Goal:** Inject `BookRepository` into `BookService` using **Setter Injection** via XML.

- Updates `applicationContext.xml` with `<property name="bookRepository" ref="bookRepository"/>`
- `BookService` gains a private field and a setter `setBookRepository(...)`
- `displayService()` now also calls `repository.displayRepository()`

**Expected Output:**
```
Loading Spring Application Context...
Spring Context loaded successfully.
Book Service is working.
Book Repository is working.
Spring Context closed.
```

---

### Exercise 4 — Creating and Configuring a Maven Project

**Goal:** Configure a Maven project with a full Spring dependency set and the Maven Compiler Plugin.

- Adds **Spring Context**, **Spring AOP**, and **Spring WebMVC**
- Configures `maven-compiler-plugin` for Java 1.8
- Follows Maven best practices with comments and property-driven versions

**Expected Output:**
```
Loading Spring Application Context...
Spring Context loaded successfully.
Book Service is working.
Book Repository is working.
Spring Context closed.
```

---

## Technologies Used

| Technology      | Version |
|-----------------|---------|
| Java            | 1.8+    |
| Spring          | 5.3.23  |
| Maven           | 3.6+    |

---

## How to Run Any Exercise

```bash
# 1. Enter the exercise folder
cd Exercise_1_Configuring_a_Basic_Spring_Application   # (or Exercise_2 / Exercise_4)

# 2. Compile
mvn clean compile

# 3. Run
mvn exec:java -Dexec.mainClass="com.library.LibraryManagementApplication"
```

Or import any exercise folder into IntelliJ IDEA / Eclipse as a Maven project and run `LibraryManagementApplication.java`.

---

## Key Concepts Covered

| Concept                         | Exercise |
|---------------------------------|----------|
| Spring Bean XML Configuration   | 1, 2, 4  |
| ClassPathXmlApplicationContext  | 1, 2, 4  |
| Setter Dependency Injection     | 2, 4     |
| Spring AOP dependency           | 4        |
| Spring WebMVC dependency        | 4        |
| Maven Compiler Plugin (Java 8)  | 1, 2, 4  |
