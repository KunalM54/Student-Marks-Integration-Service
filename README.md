# Student Marks Integration Service

A multi-module Spring Boot application demonstrating inter-service communication between a Student service and a MarkSheet service to provide integrated student records with marks.

## Overview

This application consists of two separate microservices that communicate via REST. The Student service manages student records and fetches marksheet data from the MarkSheet service to provide a unified response containing student details and academic marks across four semesters.

## Features

* Student Management
* MarkSheet Management
* Inter-Service Communication via RestTemplate
* Bulk Record Creation
* Integrated Student-Marks Response

## Tech Stack

* Java 17
* Spring Boot 4.0.3
* Spring Data JPA
* Spring Web MVC
* MySQL
* RestTemplate

## System Design / How It Works

1. **Student Service** (Port 8080): Manages student records with id, name, and address
2. **MarkSheet Service** (Port 8081): Manages academic marks with studentId, sem1, sem2, sem3, sem4
3. Student service uses RestTemplate to call MarkSheet service endpoint
4. `/student/getstudentmarks/{id}` fetches student data, calls MarkSheet service, and combines both into a unified response

## Project Structure

```
Student-Marks-Integration-Service
├── Student (Port 8080)
│   └── com.example.studentmarksintegrationservice
│       ├── StudentApplication.java
│       ├── controller
│       │   └── StudentController.java
│       ├── service
│       │   └── StudentService.java
│       ├── repository
│       │   └── StudentRepository.java
│       ├── entity
│       │   └── Student.java
│       ├── Dto
│       │   ├── StudentMarksResponse.java
│       │   └── MarksDto.java
│       └── config
│           └── AppConfig.java
│
└── MarkSheet (Port 8081)
    └── com.example.studentmarksintegrationservice.marksheet
        ├── MarkSheetApplication.java
        ├── controller
        │   └── MarksheetController.java
        ├── service
        │   └── MarksheetService.java
        ├── repository
        │   └── MarksheetRepository.java
        └── entity
            └── Marksheet.java
```

## Setup & Installation

1. Ensure Java 17 and Maven are installed
2. Create MySQL databases: `student_info_db` and `marksheet_db`
3. Configure Student service `Student/src/main/resources/application.properties`
4. Configure MarkSheet service `MarkSheet/src/main/resources/application.properties`
5. Run MarkSheet service first: `mvn spring-boot:run` (starts on port 8081)
6. Run Student service: `mvn spring-boot:run` (starts on port 8080)

## API Endpoints

### Student Service (Port 8080)

Base path: `http://localhost:8080/student`

#### 1) Save Students

* **POST** `/student/saveall`
* **Request Body**: Array of student objects

```http
POST /student/saveall
[{"name":"John","address":"New York"}]
```

#### 2) Get Student with Marks

* **GET** `/student/getstudentmarks/{id}`
* **Path Variable**: id

```http
GET /student/getstudentmarks/1
```

### MarkSheet Service (Port 8081)

Base path: `http://localhost:8081/marksheet`

#### 1) Save Marksheets

* **POST** `/marksheet/saveall`
* **Request Body**: Array of marksheet objects

```http
POST /marksheet/saveall
[{"studentId":1,"sem1":85,"sem2":90,"sem3":78,"sem4":92}]
```

#### 2) Get Marks by ID

* **GET** `/marksheet/getmarks/{id}`
* **Path Variable**: id

```http
GET /marksheet/getmarks/1
```

## Database Schema

### Student Module - `student_info_db`

### `student`

* `id` (PK)
* `name`
* `address`

### MarkSheet Module - `marksheet_db`

### `marksheet`

* `id` (PK)
* `studentId`
* `sem1`
* `sem2`
* `sem3`
* `sem4`

## Configuration Notes

**Student Service**:
* `spring.application.name=student-marks-integration-service`
* `spring.datasource.url=jdbc:mysql://localhost:3306/student_info_db`
* Server port: 8080 (default)

**MarkSheet Service**:
* `spring.application.name=marksheet`
* `spring.datasource.url=jdbc:mysql://localhost:3306/marksheet_db`
* Server port: 8081

## Future Improvements

* Add service discovery with Eureka
* Implement circuit breaker pattern
* Add authentication for both services
* Use OpenFeign instead of RestTemplate
