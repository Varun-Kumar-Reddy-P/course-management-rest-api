# Course Management REST API

A RESTful backend application developed using **Java and Spring Boot** to manage course information. The application supports CRUD operations and uses MySQL for persistent data storage through Spring Data JPA.

##  Technologies Used

- **Programming Language:** Java 25
- **Framework:** Spring Boot 4.1.2
- **ORM:** Spring Data JPA
- **Database:** MySQL
- **API:** RESTful Web Services
- **Build Tool:** Maven
- **IDE:** Eclipse

##  Features

- Create and add new courses.
- Retrieve all available courses.
- Retrieve a specific course using its ID.
- Update existing course details.
- Delete courses from the database.
- Integrated MySQL database using Spring Data JPA.
- Centralized exception handling using `@ControllerAdvice`.
- Structured error responses with message, HTTP status code, and timestamp.
- Appropriate HTTP response status codes using `ResponseEntity`.

##  Project Structure

```text
course-management-rest-api/
│
├── src/
│   ├── main/
│   │   ├── java/com/practice/springRest/
│   │   │   ├── Course.java
│   │   │   ├── CourseController.java
│   │   │   ├── CourseRepository.java
│   │   │   ├── CourseService.java
│   │   │   ├── SpringRestApplication.java
│   │   │   └── exception/
│   │   │       ├── ErrorResponse.java
│   │   │       └── GlobalExceptionHandler.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

##  REST API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/courses` | Retrieve all courses |
| GET | `/courses/{id}` | Retrieve a course by ID |
| POST | `/courses` | Add a new course |
| PUT | `/courses/{id}` | Update an existing course |
| DELETE | `/courses/{id}` | Delete a course |

##  Sample API Requests

### 1. Add a Course

**POST** `/courses`

Request Body:

```json
{
  "id": 1,
  "name": "Java Programming",
  "author": "James Gosling"
}
```

### 2. Get All Courses

**GET** `/courses`

Returns a list of all available courses.

### 3. Get Course by ID

**GET** `/courses/1`

Returns the course with the specified ID.

### 4. Update a Course

**PUT** `/courses/1`

Request Body:

```json
{
  "name": "Advanced Java",
  "author": "James Gosling"
}
```

### 5. Delete a Course

**DELETE** `/courses/1`

Deletes the course with the specified ID.

##  Setup and Installation

### Prerequisites

- Java Development Kit (JDK 25)
- MySQL Server
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/Varun-Kumar-Reddy-P/course-management-rest-api.git
```

### Step 2: Navigate to the Project

```bash
cd course-management-rest-api
```

### Step 3: Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE course_practice_db;
```

### Step 4: Configure Database Credentials

Set the following environment variables before running the application:

- `DB_URL` – MySQL database URL
- `DB_USERNAME` – Your MySQL username
- `DB_PASSWORD` – Your MySQL password

Do not commit actual database credentials to GitHub.

### Step 5: Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application starts at:

`http://localhost:8080`

##  API Testing

You can test the REST API endpoints using **Postman** by sending GET, POST, PUT, and DELETE requests.

##  Learning Outcomes

Through this project, I gained practical experience in:

- Building RESTful APIs using Spring Boot.
- Understanding Controller, Service, and Repository layers.
- Performing database operations using Spring Data JPA.
- Working with HTTP methods and status codes.
- Handling exceptions globally.
- Integrating Spring Boot applications with MySQL.

##  Author

**Varun Kumar Reddy Pothula**

[GitHub](https://github.com/Varun-Kumar-Reddy-P)

