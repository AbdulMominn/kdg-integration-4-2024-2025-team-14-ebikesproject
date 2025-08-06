# E-Bike Management System

## Team Number: Integration 14

## Team Members
- Hasham Abdullah  
- AbdulMominn  
- Huzaifa Imran  
- Liudmyla Zhukova  

---

## Project Description

The **E-Bike Management System** is a web-based application built with Spring Boot to manage and streamline the operations of an e-bike business. It includes full-stack features such as:

- User authentication and role-based access control (Customer,Technician,Admin and Super Admin)
- Cloud database for test results.
- Clean architecture with separation between controllers and services
- PostgreSQL database (Dockerized for development)
---

## Build and Run Instructions

### Prerequisites

- Java 17 or higher 
- Gradle
- Docker and Docker Compose (for database setup)

---

### Clone the Repository

git https://gitlab.com/kdg-ti/integration-4/2024-2025/team-14/ebikesproject.git

### Build the Application
./graddle build

### Run the Application
./graddle bootRun

### Running PostgreSQL with Docker Compose
docker-compose up -d

### Accessing the Application
- Once the application is running, access it at:
http://localhost:8080/Login
- You can also access the public version of this application at:
https://bikes-team14.duckdns.org

### Notes
- Ensure Docker is running before using Docker Compose.
- For development, use the default Spring profile.
- Update application.properties for production deployment configurations.


## Test User Accounts

The following users are available for testing:

| Email                      | Role          | Password  |
|----------------------------|---------------|-----------|
| john.doe@example.com       | SUPERADMIN    | 12345678  |
| jane.smith@example.com     | ADMINISTRATOR | 12345678  |
| alice.johnson@example.com  | TECHNICIAN    | 12345678  |
| bob.brown@example.com      | CUSTOMER      | 12345678  |
