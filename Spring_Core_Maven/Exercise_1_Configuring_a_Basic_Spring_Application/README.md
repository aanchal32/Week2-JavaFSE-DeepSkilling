# Exercise 1: Configuring a Basic Spring Application

## Objective

Set up a Maven-based Spring project for a Library Management application.  
Configure Spring beans using **XML-based configuration** (`applicationContext.xml`) and verify that the Spring container correctly instantiates and manages those beans.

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
Exercise_1_Configuring_a_Basic_Spring_Application/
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
│       │               └── BookService.java
│       └── resources/
│           └── applicationContext.xml                      ← Spring XML config
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## How to Run

### Prerequisites
- JDK 1.8 or higher installed
- Maven 3.6+ installed

### Steps

1. Navigate to the exercise directory:
   ```bash
   cd Exercise_1_Configuring_a_Basic_Spring_Application
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.library.LibraryManagementApplication"
   ```

   Or run directly from your IDE by executing `LibraryManagementApplication.java`.

---

## Expected Output

```
Loading Spring Application Context...
Spring Context loaded successfully.
Book Service is working.
Spring Context closed.
```

---

## Key Concepts Demonstrated

- Creating a Maven project with Spring Core dependencies
- Defining Spring beans in `applicationContext.xml`
- Loading the `ClassPathXmlApplicationContext`
- Retrieving a bean by ID from the Spring container
