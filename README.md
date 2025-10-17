# Spring Boot Blog Backend

This is a simple blog backend built with **Spring Boot**, **MySQL**, and **JWT Authentication**.

## 🚀 Features
- User Registration & Login (JWT-based)
- Create, Read, Update, Delete posts
- Validation and owner-based authorization
- RESTful API design

## 🛠 Setup Instructions
1. Create a database named `blogdb` in MySQL
2. Update your username/password in `src/main/resources/application.properties`
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. The app will start at: `http://localhost:1234`

## 📡 API Endpoints
| Method | Endpoint | Description |
|---------|-----------|-------------|
| POST | /api/auth/register | Register new user |
| POST | /api/auth/login | Login user and get JWT token |
| GET | /api/posts | Get all posts or search |
| GET | /api/posts/{id} | Get single post |
| POST | /api/posts | Create post |
| PUT | /api/posts/{id} | Update post |
| DELETE | /api/posts/{id} | Delete post |

## 🧑‍💻 Author
Developed by a Java Developer.
