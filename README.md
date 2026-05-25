# Hospital Management System

A comprehensive **Spring Boot-based Hospital Management System** designed to manage patients, doctors, appointments, authentication, and hospital operations efficiently.

---

## 🚀 Features

- 🔐 JWT Authentication & Authorization
- 🔑 OAuth2 Login (Google & GitHub)
- 👨‍⚕️ Doctor Management
- 🏥 Hospital Management
- 🧑‍🤝‍🧑 Patient Management
- 📅 Appointment Scheduling
- 🩸 Blood Group Management
- 📦 RESTful APIs
- 🗄️ MySQL Database Integration
- ⚡ Kafka Integration
- 🧪 Unit Testing
- 🔒 Spring Security
- 📄 DTO Pattern Implementation
- 🧰 Repository-Service-Controller Architecture

---

# 🛠️ Tech Stack

## Backend
- Java 17+
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT Authentication
- OAuth2 Client

## Database
- MySQL

## Messaging
- Apache Kafka

## Build Tool
- Maven

---

# 📂 Project Structure

```text
src/
 ├── main/
 │   ├── java/com/vinay/hospital_management_system/
 │   │   ├── controller/
 │   │   ├── service/
 │   │   ├── repository/
 │   │   ├── entity/
 │   │   ├── dto/
 │   │   ├── security/
 │   │   ├── configration/
 │   │   └── model/
 │   │
 │   └── resources/
 │       ├── application.yml
 │       ├── application.properties
 │       └── data.sql
 │
 └── test/
```

---

# ⚙️ Configuration

## Environment Variables

Create a local secret configuration file:

```text
src/main/resources/application-secret.properties
```

Example:

```properties
DB_URL=jdbc:mysql://localhost:3306/hospital_db
DB_USERNAME=root
DB_PASSWORD=your_password

JWT_SECRET_KEY=your_secret_key

GOOGLE_CLIENT_ID=your_google_client_id
GOOGLE_CLIENT_SECRET=your_google_client_secret

GITHUB_CLIENT_ID=your_github_client_id
GITHUB_CLIENT_SECRET=your_github_client_secret
```

---

# ▶️ Run the Project

## Clone Repository

```bash
git clone https://github.com/vinaybarfa/hospital-management-system.git
```

## Navigate to Project

```bash
cd hospital-management-system
```

## Build Project

```bash
mvn clean install
```

## Run Application

```bash
mvn spring-boot:run
```

---

# 🔗 API Base URL

```text
http://localhost:8080/api/v1
```

---

# 🔒 Security

This project uses:

- JWT Token Authentication
- OAuth2 Login
- Role-Based Authorization
- Spring Security Filters

---

# 🧪 Testing

Run tests using:

```bash
mvn test
```

---

# 📌 Future Enhancements

- Docker Support
- Kubernetes Deployment
- CI/CD Pipeline
- Email Notifications
- Payment Gateway Integration
- Swagger/OpenAPI Documentation
- Redis Caching

---

# 👨‍💻 Author

## Vinay Barfa

GitHub:
https://github.com/vinaybarfa

Project Repository:
https://github.com/vinaybarfa/hospital-management-system.git
