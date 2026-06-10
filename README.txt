# 🎓 Student Management System

A console-based **Student Management System** developed in **Java** using **JDBC** and **MySQL**. This project demonstrates database connectivity, CRUD operations, PreparedStatement usage, and Object-Oriented Programming concepts.

---

## 📌 Features

* Add Student
* View All Students
* Search Student
* Delete Student
* MySQL Database Integration
* JDBC Connectivity
* PreparedStatement for Secure Queries
* DAO (Data Access Object) Architecture
* Layered Project Structure

---

## 🛠️ Technologies Used

* Java 21
* JDBC
* MySQL
* Maven
* IntelliJ IDEA

---

## 📂 Project Structure

```text
src/main/java/com/studentmanagement
│
├── config
│   └── DatabaseConfig.java
│
├── dao
│   ├── StudentDAO.java
│   └── impl
│       └── StudentDAOImpl.java
│
├── model
│   └── Student.java
│
├── service
│   └── StudentService.java
│
└── Main.java
```

---

## 🗄️ Database Schema

```sql
CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students(
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    dob DATE,
    email VARCHAR(100),
    phone VARCHAR(20),
    department VARCHAR(100),
    enrollment_date DATE
);
```

---

## ⚙️ JDBC Configuration

Update your database credentials in:

```java
DatabaseConfig.java
```

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/student_management";

private static final String USER = "root";

private static final String PASSWORD = "your_password";
```

---

## 🚀 How to Run

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/student-management-system.git
```

### 2. Open Project

Open the project in IntelliJ IDEA.

### 3. Configure MySQL

Create the database and table using the SQL script above.

### 4. Update Database Credentials

Modify the username and password in `DatabaseConfig.java`.

### 5. Run Application

Execute:

```java
Main.java
```

---

## 📸 Sample Output

```text
=================================
 STUDENT MANAGEMENT SYSTEM
=================================
1. Add Student
2. View All Students
3. Search Student
4. Delete Student
5. Exit
Enter Choice: 1

Student ID: 001
First Name: Akshay
Last Name: Patil
Date Of Birth (yyyy-mm-dd): 2006-06-06
Email: akshay@gmail.com
Phone: 51615810630
Department: AIDS
Enrollment Date (yyyy-mm-dd): 2024-08-08

MySQL Driver Loaded Successfully!
Student Added Successfully!

=================================
 STUDENT MANAGEMENT SYSTEM
=================================
1. Add Student
2. View All Students
3. Search Student
4. Delete Student
5. Exit
Enter Choice: 2

===== STUDENT LIST =====
ID : 1 | Student ID : 001 | Name : Akshay Patil | Department : AIDS

=================================
 STUDENT MANAGEMENT SYSTEM
=================================
1. Add Student
2. View All Students
3. Search Student
4. Delete Student
5. Exit
Enter Choice: 3

Enter Keyword: Akshay

===== SEARCH RESULT =====
ID : 1 | Student ID : 001 | Name : Akshay Patil

=================================
 STUDENT MANAGEMENT SYSTEM
=================================
1. Add Student
2. View All Students
3. Search Student
4. Delete Student
5. Exit
Enter Choice: 4

Enter Student ID To Delete: 1

Student Deleted Successfully!

=================================
 STUDENT MANAGEMENT SYSTEM
=================================
1. Add Student
2. View All Students
3. Search Student
4. Delete Student
5. Exit
Enter Choice: 2

No Students Found!
```

---

## 🎯 Learning Outcomes

* JDBC Database Connectivity
* CRUD Operations
* PreparedStatement Usage
* DAO Design Pattern
* MySQL Integration
* Exception Handling
* Layered Architecture
* Maven Dependency Management

---


