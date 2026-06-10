package com.studentmanagement.util;

public class QueryBuilder {

    public static String buildStudentSearchQuery() {

        return """
                SELECT * FROM students
                WHERE student_id LIKE ?
                OR first_name LIKE ?
                OR last_name LIKE ?
                OR email LIKE ?
                OR department LIKE ?
                """;
    }
}