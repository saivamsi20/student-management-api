# Student Management REST API 🎓

A robust RESTful API built with **Spring Boot** and **PostgreSQL** to manage student records. This project demonstrates backend development best practices, including database integration, data validation, global exception handling, and automated testing.

## 🚀 Tech Stack

* **Language:** Java 17 (or your version)
* **Framework:** Spring Boot 3.x
* **Database:** PostgreSQL
* **ORM:** Spring Data JPA / Hibernate
* **Validation:** Spring Boot Starter Validation
* **Testing:** JUnit 5, Mockito, MockMvc
* **Tools:** Lombok, Maven/Gradle, Postman

## ✨ Features

* **CRUD Operations:** Create, Read, Update, and Delete student records.
* **Custom Business Logic:** Dedicated endpoint to calculate and fetch the top-performing student.
* **Data Validation:** Strict input validation (e.g., valid email formats, marks between 0-100, non-blank names).
* **Global Exception Handling:** Clean, structured JSON error responses using `@RestControllerAdvice` for 404 (Not Found) and 400 (Bad Request) errors.
* **Automated Testing:** Comprehensive Unit and Integration tests for the Service layer.

## 🛠️ Setup and Installation

### Prerequisites
* Java Development Kit (JDK) 17 or higher
* PostgreSQL installed and running locally
* Maven or Gradle (depending on your setup)

### 1. Database Configuration
Create a database in PostgreSQL named `studentdb`. Then, update the `src/main/resources/application.properties` file with your local database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/studentdb
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
