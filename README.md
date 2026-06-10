# Task 4: Role-Based Access Control & Security Integration

This repository contains the final implementation for **Task 4** of the Java Full Stack Web Development Internship at **Maincrafts Technology**. This milestone focuses on production-grade application security, introducing **Authentication** and **Role-Based Access Control (RBAC)** to protect sensitive administrative endpoints.

## 🚀 Project Overview
The objective of this task is to secure the Contact Management Dashboard built during Task 3. Using **Spring Security**, the backend intercepts requests to ensure that only authenticated users possessing the explicit `ADMIN` role can query contact histories or load the interactive dashboard layout. All system credentials are securely stored using industry-standard **BCrypt password hashing**.

---

## 🛠️ Tech Stack
- **Frontend:** HTML5, CSS3, JavaScript (Fetch API)
- **Backend:** Java 25, Spring Boot 4.0.6 (Web, Data JPA, Security)
- **Database:** MySQL
- **Security:** Spring Security, BCrypt Hashing Engine
- **Build Tool:** Maven

---

## ✨ Core Security Features
- **URL-Level Authorization:** Access control rules restrict endpoints dynamically based on user identity permissions.
- **BCrypt Encryption:** Passwords are mathematically salted and hashed using a strong cryptographic adaptive function before database insertion.
- **Session Lifecycle Management:** Features a secure, server-validated logout channel that invalidates sessions immediately upon click.
- **Mixed Content & Driver Guardrails:** Connection properties explicitly handle key exchanges over unencrypted networks securely (`allowPublicKeyRetrieval=true`).

---

## 🔐 Sample Administrative Credentials
On application initialization, a default system administrator profile is safely provisioned inside the relational table for benchmarking and review:

* **Username:** `admin`
* **Password:** `adminPassword123`
* **Assigned Authority Role:** `ROLE_ADMIN`

---

## 🛣️ System Security Rules

| HTTP Method | Endpoint | Access Level | Post-Intercept Behavior |
| :--- | :--- | :--- | :--- |
| **GET / POST** | `/index.html` , `/submit-form` | **Public** (`.permitAll()`) | Standard access to fill/submit the contact form. |
| **GET** | `/dashboard.html` | **Admin Only** (`hasAuthority('ROLE_ADMIN')`) | Intercepted; Unauthenticated traffic is redirected to `/login`. |
| **GET** | `/contacts` | **Admin Only** (`hasAuthority('ROLE_ADMIN')`) | Returns `401 Unauthorized` or standard login prompt if accessed raw. |
| **POST** | `/logout` | **Authenticated Only** | Destroys current security context and safely returns user to `/index.html`. |

---

## 📦 How to Run and Test Locally

### 1. Fire Up the Relational Layer
Ensure your local MySQL database engine is active and running. The structural schema will automatically adapt to build the underlying target `users` mapping grid on launch:
```sql
CREATE DATABASE maincrafts_db;  
```

### 2. Run the Main Application
Import the workspace inside your IDE (e.g., IntelliJ IDEA) and run DemoApplication.java.
Alternatively, run via terminal:
```bash
./mvnw spring-boot:run
```

### 3. Verify the Secure Flow
1. Public Test: Navigate to http://localhost:8080/index.html. You can fill and submit forms          without login barriers.

2. Interception Test: Open an Incognito Window and try to bypass security by heading straight to http://localhost:8080/dashboard.html. The application will immediately redirect you to the standard login terminal.

3. Authentication Test: Enter the username admin and password adminPassword123. Upon success, you are granted safe route access back onto your interactive dashboard matrix.

4. Session Termination Test: Hit the 🚪 Logout button on the dashboard interface to safely discard your secure session cookie.
