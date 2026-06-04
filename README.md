# Student Management Microservices System

A microservices-based Student Management System built using Spring Boot, Spring Cloud Netflix Eureka, Spring Data JPA, MySQL, and WebClient. This project demonstrates service discovery and inter-service communication in a distributed architecture.

## 🚀 Overview

This project consists of four independent microservices:

* **Eureka Server** – Service Registry
* **Student Service** – Main service containing student information
* **Address Service** – Provides student address details
* **Marks Service** – Provides student academic marks

The Student Service communicates with Address Service and Marks Service through Eureka Service Discovery and aggregates the data into a single response.

---

## 🛠️ Tech Stack

* Java 17
* Spring Boot
* Spring Cloud Netflix Eureka
* Spring Data JPA
* MySQL
* WebClient
* Maven
* Lombok

---

## 🏗️ Microservices Architecture

```text
                     +------------------+
                     |   Eureka Server  |
                     |      :8761       |
                     +--------+---------+
                              |
          -----------------------------------------
          |                    |                  |
          |                    |                  |
+---------v--------+  +--------v--------+  +------v-------+
| Student Service  |  | Address Service |  | Marks Service|
|      :8081       |  |      :8089      |  |     :8082    |
+------------------+  +-----------------+  +--------------+

```

Student Service fetches data from both Address Service and Marks Service using Eureka Service Discovery and returns a consolidated response.

---

## 📂 Project Structure

```text
Microservices-Assignment
│
├── EurekaServer
├── StudentService
├── AddressService
└── MarksService
```

---

## ⚙️ Features

### Eureka Server

* Service registration and discovery
* Centralized service registry

### Student Service

* Create Student
* Get All Students
* Get Student By ID
* Communicates with Address Service
* Communicates with Marks Service

### Address Service

* Store Student Address
* Fetch Address by Student ID

### Marks Service

* Store Student Marks
* Fetch Marks by Student ID

---

## 📸 Eureka Dashboard

```markdown
![Eureka Dashboard](screenshots/eureka-dashboard.png)
```

The Eureka dashboard displays all registered microservices and their current status.

---

## 📸 Final Aggregated Response

```markdown
![Final Response](screenshots/final-response.png)
```

The Student Service successfully aggregates data from Address Service and Marks Service into a single API response.

---

## 🗄️ Database Design

### Student Table

| Column  | Type    |
| ------- | ------- |
| id      | BIGINT  |
| name    | VARCHAR |
| age     | INT     |
| roll_no | VARCHAR |

### Address Table

| Column     | Type    |
| ---------- | ------- |
| id         | BIGINT  |
| student_id | BIGINT  |
| city       | VARCHAR |
| state      | VARCHAR |
| pincode    | VARCHAR |

### Marks Table

| Column             | Type   |
| ------------------ | ------ |
| id                 | BIGINT |
| student_id         | BIGINT |
| java_marks         | INT    |
| spring_marks       | INT    |
| microservice_marks | INT    |

---

## 🔍 API Endpoints

### Student Service

| Method | Endpoint      |
| ------ | ------------- |
| GET    | /student      |
| GET    | /student/{id} |
| POST   | /student      |

### Address Service

| Method | Endpoint                     |
| ------ | ---------------------------- |
| GET    | /address/student/{studentId} |
| POST   | /address                     |

### Marks Service

| Method | Endpoint                   |
| ------ | -------------------------- |
| GET    | /marks/student/{studentId} |
| POST   | /marks                     |

---

## 📦 Sample Response

```json
{
  "id": 1,
  "name": "Nitin",
  "age": 21,
  "rollNo": "CS101",
  "address": {
    "id": 4,
    "studentId": 1,
    "city": "Bhopal",
    "state": "MP",
    "pincode": "462001"
  },
  "marks": {
    "id": 1,
    "studentId": 1,
    "javaMarks": 90,
    "springMarks": 85,
    "microserviceMarks": 95
  }
}
```

---

## 🎯 Learning Outcomes

Through this project I learned:

* Microservices Architecture
* Service Discovery using Netflix Eureka
* Inter-Service Communication using WebClient
* Spring Data JPA and MySQL Integration
* REST API Development
* DTO-based Response Aggregation
* Distributed System Fundamentals

---

## 👨‍💻 Author

**Nitin Sahu**

This project marks my first hands-on implementation of Microservices Architecture using Spring Boot and Netflix Eureka.
