package com.studentmanagement.config;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {

        try (Connection con = DatabaseConfig.getConnection();
             Statement stmt = con.createStatement()) {

            String studentTable = """
                    CREATE TABLE IF NOT EXISTS students(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        student_id VARCHAR(20) UNIQUE NOT NULL,
                        first_name VARCHAR(50),
                        last_name VARCHAR(50),
                        dob DATE,
                        email VARCHAR(100),
                        phone VARCHAR(20),
                        department VARCHAR(50),
                        enrollment_date DATE
                    )
                    """;

            String courseTable = """
                    CREATE TABLE IF NOT EXISTS courses(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        course_code VARCHAR(20) UNIQUE NOT NULL,
                        course_name VARCHAR(100),
                        credits INT,
                        department VARCHAR(50)
                    )
                    """;

            String enrollmentTable = """
                    CREATE TABLE IF NOT EXISTS enrollments(
                        id INT PRIMARY KEY AUTO_INCREMENT,
                        student_id INT,
                        course_id INT,
                        enrollment_date DATE,

                        FOREIGN KEY(student_id)
                        REFERENCES students(id),

                        FOREIGN KEY(course_id)
                        REFERENCES courses(id)
                    )
                    """;

            stmt.execute(studentTable);
            stmt.execute(courseTable);
            stmt.execute(enrollmentTable);

            System.out.println(
                    "Database Tables Created Successfully!"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}