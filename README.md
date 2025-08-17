# E-Bike Management System

## Team Number: Integration 14

## Team Members
- Hasham Abdullah  
- Abdul Mominn  
- Huzaifa Imran  
- Liudmyla Zhukova  

---

## Project Description

The **E-Bike Management System** is a web-based application built with Spring Boot to manage and streamline the operations of an e-bike business. It includes full-stack features such as:

- User authentication and role-based access control (Customer, Technician, Admin, and Super Admin)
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
./gradle build

### Run the Application
./gradle bootRun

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

---

## Test User Accounts

The following users are available for testing:

| Email                      | Role          | Password  |
|----------------------------|---------------|-----------|
| john.doe@example.com       | SUPERADMIN    | 12345678  |
| jane.smith@example.com     | ADMINISTRATOR | 12345678  |
| alice.johnson@example.com  | TECHNICIAN    | 12345678  |
| bob.brown@example.com      | CUSTOMER      | 12345678  |

---

## Architecture

### Repository Layer
The Repository Layer is responsible for communication with the database.
All the Repository interfaces extend JpaRepository. Some methods are generated automatically and don't need to be defined.

### Service Layer
The Service Layer is responsible for connecting the Repository Layer to the rest of the project and implementing additional business logic.
The Service classes not only communicate with the Repository Layer, but also log errors or info messages for the easier debug, prepare the environment for the repository transactions, and defy domain-specific rules and calculations.

Aside from the Service classes focused on communication with the Repository Layer, there are some with the specific logic:
- TestReportService - also processes CSV files and calculates performance and health metrics from raw measurements;
- TestReportCalculationService - provides calculation logic for analyzing test report data;
- QRCodeService - generates QR codes for the test reports;
- MailService - sends the email to the user.

### Security Configuration Layer
The Security Configuration Layer is responsible for authentication and authorization in the system. It uses Spring Security to ensure that users can only access resources permitted by their roles.

Authentication
- CustomUserDetails - extends Spring Security’s User class, storing additional fields;
- CustomUserDetailsService - loads user information from the database (UserRepository) and provides it to Spring Security.

Authorization
- SecurityConfig - defines role-based access rules (which pages are allowed to visit for each role), public endpoints.

Login and Logout
- CustomAuthenticationSuccessHandler - redirects users to different dashboards based on their role after successful login, handles logout.

### Domain Layer
The Domain Layer represents the core concepts of the application.

Classes (Entities)
- Log - Information about the error/action, that can be later seen by the SuperAdmin;
- PasswordSetupToken - A token (individual for every new user) that allows the user to change the password to their account;
- Test - General test information;
- TestReport - Information about the results of the test;
- TestBench - Information about Test Benches, their locations and assigned users;
- User - General user information;
- UserVehicle - Defies the single vehicle owned by a single user, with some additional information about the specific vehicle's state;
- Vehicle - The general characteristic of the specific bike model.

Enums
- BikeSize - Defies the size of the vehicle (Small, Medium, Large);
- LogSeverity - Defies the importance of the Log message;
- LogType - Defies the type of the log message;
- Roles - Defies the User roles;
- Status - Defies the status of the Test, tells if it is still in progress/finished/failed...;
- TestType - Defies the types of the Tests that can be conducted;
- VehicleType - Defies the types of the vehicles (Scooter, E-bike);

### Controllers
Controllers are responsible for handling incoming user requests and returning responses (pages, information).
Controllers receive the request from users or from the website itself, validate if the user is authorized for the operation, prepare and provide the information.

### View Models & DTOs
View Models & DTOs are the way of structuring data, so it could be easily accessible and usable for both the internal domain/entities and the data sent/presented to the client/other applications.

### Converters
Converters covert the data that might have been received from the user to the format acceptable for the application usage (e.g. String -> Enum).

### Exception Handler
The Exception Handler creates the log record when the error occurs, which the SuperAdmin can later see.

---

## Profiles
- dev - Profile for the development process. It uses the Docker database. 

When starting the application with this profile for the first time you may use:
```
spring.jpa.hibernate.ddl-auto=create
spring.sql.init.mode=always
```
Which will populate the database with the data from the sata.sql. You may later change it to `update` and `never` accordingly.

- git - Profile specifically for the gitlab CI/CD pipeline. 
- prod - Profile for the live deployment. It uses the Azure Database. 
For it to work from the local computer, you will need to ask someone from the team to add your ip address to the allowed ip addresses of the database.