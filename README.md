# 📚 Library Management System – Spring Boot REST API

A **Library Management System backend** built using **Spring Boot**, **Spring Data JPA**, **MySQL**, and **Swagger UI**.  
This project exposes REST APIs to manage **Students**, **Library Cards**, **Authors**, and **Books**.

Designed for **learning, academic projects, and portfolio showcase**.

---

## 🚀 Features

### 👨‍🎓 Student Module
- Add a new student
- Auto-generate library card on student creation
- Fetch student by ID
- Fetch all students
- Update student mobile number

### 🪪 Library Card
- Auto-issued when a student is added
- Card expiry = 1 year from issue date
- Card status management (Activated / Deactivated)

### ✍️ Author Module
- Add author
- Get author by ID
- Get all authors
- Delete author
- One-to-Many relationship with books

### 📘 Book Module
- Add book and assign to author
- Each book belongs to one author

### 🧪 API Testing
- Integrated **Swagger UI** for easy API testing and documentation

---

## 🛠 Tech Stack

| Technology | Purpose |
|-----------|--------|
| Java 17 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | ORM |
| Hibernate | JPA Provider |
| MySQL | Database |
| Swagger (Springdoc OpenAPI) | API Documentation |
| Maven | Dependency Management |

---

## 📂 Project Structure


com.app.librarymanagement
│
├── Controller
│ ├── StudentController.java
│ ├── AuthorController.java
│
├── Service
│ ├── StudentService.java
│ ├── AuthorService.java
│ └── Implementation
│
├── Repository
│ ├── StudentRepository.java
│ ├── AuthorRepository.java
│
├── model
│ ├── Student.java
│ ├── Card.java
│ ├── Author.java
│ ├── Book.java
│
├── Enums
│ ├── Department.java
│ ├── Status.java
│
└── LibraryManagementApplication.java


