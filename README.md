# School Management System

A Spring Boot application for managing students and teachers in a school environment. This project demonstrates proficiency in Java and Spring Boot framework integration.

## Technologies Used

*   **Java 17**: Core programming language.
*   **Spring Boot 3.1.2**: Framework for simplified Spring development.
    *   **Spring Web**: For building the web layer (MVC).
    *   **Spring Data JPA**: For easier database interaction.
    *   **Thymeleaf**: Server-side Java template engine for the UI.
*   **H2 Database**: In-memory database for development and testing.
*   **Maven**: Dependency management and build tool.
*   **JUnit 5**: For unit testing.
*   **Mockito**: For mocking dependencies.

## Features

*   **Student Management**:
    *   List all students (supports **pagination** and **sorting**).
    *   Add new students.
    *   Edit existing student details.
    *   Delete students.
*   **Teacher Management**:
    *   List all teachers (supports **pagination** and **sorting**).
    *   Add new teachers.
    *   Edit existing teacher details.
    *   Delete teachers.

## Testing

Access comprehensive testing tools and reports to ensure code quality.

### Running Unit Tests

Run all unit tests using Maven:

```bash
./mvnw clean test
```

### Generating HTML Reports

Generate a readable HTML report for test results:

```bash
./mvnw surefire-report:report-only
```

The report will be available at: `target/site/surefire-report.html`

## Getting Started

### Prerequisites

*   Java Development Kit (JDK) 17 or later.
*   Maven 3.6+ (Optional, as `mvnw` is included).

### Installation

1.  Clone the repository:
    ```bash
    git clone https://github.com/your-username/school-management-system.git
    cd school-management-system
    ```

2.  Build the project:
    ```bash
    ./mvnw clean install
    ```

### Running the Application

1.  Run the application using the Maven wrapper:
    ```bash
    ./mvnw spring-boot:run
    ```

2.  Open your browser and navigate to:
    *   Home: `http://localhost:8080/` (or specific endpoint like `http://localhost:8080/students`)

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/school/management/
│   │       ├── controller/   # Web Controllers (StudentController, TeacherController)
│   │       ├── entity/       # JPA Entities
│   │       ├── repository/   # Data Access Layer
│   │       └── service/      # Business Logic
│   └── resources/
│       ├── templates/        # Thymeleaf views
│       └── application.properties # Configuration
```

## Contributing

1.  Fork the repository.
2.  Create your feature branch (`git checkout -b feature/AmazingFeature`).
3.  Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4.  Push to the branch (`git push origin feature/AmazingFeature`).
5.  Open a Pull Request.
