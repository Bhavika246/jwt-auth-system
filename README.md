# 🔐 JWT Authentication System

## 🚀 Features

* User Signup & Login
* JWT Authentication (Access + Refresh Token)
* Role-Based Authorization (USER / ADMIN)
* Secure Password Storage using BCrypt
* Spring Security Integration
* MySQL Database

## 🛠 Tech Stack

* Java, Spring Boot
* Spring Security
* JWT (jjwt)
* MySQL
* Maven

## 📌 API Endpoints

### Signup

POST /auth/signup

### Login

POST /auth/login

### Refresh Token

POST /auth/refresh

### Protected API

GET /home

## 🔑 Authorization Header

Authorization: Bearer <token>

## ▶️ Run Locally

1. Clone repo
2. Configure MySQL in application.properties
3. Run Spring Boot app
4. Test using Postman
