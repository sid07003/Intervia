# Intervia 🎤 | Mock Interview Platform

Intervia is a full-stack platform designed to simulate real-world interview experiences for students by connecting them with professionals for mock interviews. It facilitates profile creation, resume and project uploads, slot booking, feedback sharing — all while maintaining a robust microservices-friendly backend using Spring Boot, Docker, and Kafka.

---

## 🏗️ Project Architecture

- **Backend:** Java + Spring Boot
- **Database:** MySQL (with Spring Data JPA)
- **Real-time Messaging:** Apache Kafka
- **Containerization:** Docker Compose
- **Security:** JWT Authentication
- **Frontend:** *(To be integrated separately)*

---

## 📁 Modules and Entities

### 📌 Core Entities:
- `Users`: Basic user details including authentication
- `Profiles`: In-depth user data such as skills, education, role (student/professional)
- `Resumes`: Uploaded resume links or data
- `Projects`: Student/Professional projects
- `SlotsBooking`: Booking slots for interviews
- `Interviews`: Holds actual interview data and feedback
- `KafkaMessage`: Event-driven messaging model

---

## 📚 Features

### ✅ User Management
- Register/login as either **student** or **professional**
- JWT-based secured APIs

### 👤 Profile Management
- Create and update profile
- Upload resume and projects
- Role-based profile rendering

### 📅 Interview Booking
- Students can see available slots
- Professionals can add availability
- Students can request for an interview.

### 🗣️ Interview Feedback
- Professionals can accept/decline interview
- Professionals will add feedback(compulsory) after declining interview so that student could know why they were rejected.
- Feedback shown to students

### ⚡ Kafka Integration
- Handles asynchronous tasks like ranking and scoring professionals on the basis of profile.

### 🐳 Docker Setup
- services like Kafka and Zookeeper are containerized using Docker Compose. *(No Dockerfile required for Spring Boot app; running locally with Maven)*

---

## ⚙️ Tech Stack

| Layer          | Tech Stack                  |
|----------------|-----------------------------|
| Backend        | Spring Boot, Spring Security|
| Database       | MySQL                       |
| Auth           | JWT                         |
| Messaging      | Apache Kafka                |
| ORM            | Spring Data JPA             |
| Build Tool     | Maven                       |
| Containerization | Docker, Docker Compose    |


