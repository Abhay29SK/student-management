package com.studentmanagement.dao.impl;

import com.studentmanagement.config.DatabaseConfig;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void addStudent(Student student) {

        String sql = """
                INSERT INTO students
                (student_id, first_name, last_name, dob,
                 email, phone, department, enrollment_date)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getFirstName());
            ps.setString(3, student.getLastName());

            ps.setDate(4, Date.valueOf(student.getDob()));

            ps.setString(5, student.getEmail());
            ps.setString(6, student.getPhone());
            ps.setString(7, student.getDepartment());

            ps.setDate(8,
                    Date.valueOf(student.getEnrollmentDate()));

            ps.executeUpdate();

            System.out.println("Student Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateStudent(Student student) {

        String sql = """
                UPDATE students
                SET student_id=?,
                    first_name=?,
                    last_name=?,
                    dob=?,
                    email=?,
                    phone=?,
                    department=?,
                    enrollment_date=?
                WHERE id=?
                """;

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getFirstName());
            ps.setString(3, student.getLastName());

            ps.setDate(4,
                    Date.valueOf(student.getDob()));

            ps.setString(5, student.getEmail());
            ps.setString(6, student.getPhone());
            ps.setString(7, student.getDepartment());

            ps.setDate(8,
                    Date.valueOf(student.getEnrollmentDate()));

            ps.setInt(9, student.getId());

            ps.executeUpdate();

            System.out.println("Student Updated Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteStudent(int id) {

        String sql =
                "DELETE FROM students WHERE id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Student getStudentById(int id) {

        String sql =
                "SELECT * FROM students WHERE id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setStudentId(
                        rs.getString("student_id"));

                student.setFirstName(
                        rs.getString("first_name"));

                student.setLastName(
                        rs.getString("last_name"));

                if (rs.getDate("dob") != null) {
                    student.setDob(
                            rs.getDate("dob")
                                    .toLocalDate());
                }

                student.setEmail(
                        rs.getString("email"));

                student.setPhone(
                        rs.getString("phone"));

                student.setDepartment(
                        rs.getString("department"));

                if (rs.getDate("enrollment_date") != null) {
                    student.setEnrollmentDate(
                            rs.getDate("enrollment_date")
                                    .toLocalDate());
                }

                return student;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Student> getAllStudents() {

        List<Student> students =
                new ArrayList<>();

        String sql =
                "SELECT * FROM students";

        try (Connection con = DatabaseConfig.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Student student = new Student();

                student.setId(
                        rs.getInt("id"));

                student.setStudentId(
                        rs.getString("student_id"));

                student.setFirstName(
                        rs.getString("first_name"));

                student.setLastName(
                        rs.getString("last_name"));

                if (rs.getDate("dob") != null) {
                    student.setDob(
                            rs.getDate("dob")
                                    .toLocalDate());
                }

                student.setEmail(
                        rs.getString("email"));

                student.setPhone(
                        rs.getString("phone"));

                student.setDepartment(
                        rs.getString("department"));

                if (rs.getDate("enrollment_date") != null) {
                    student.setEnrollmentDate(
                            rs.getDate("enrollment_date")
                                    .toLocalDate());
                }

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    @Override
    public List<Student> searchStudents(String keyword) {

        List<Student> students =
                new ArrayList<>();

        String sql = """
                SELECT * FROM students
                WHERE student_id LIKE ?
                OR first_name LIKE ?
                OR last_name LIKE ?
                OR email LIKE ?
                OR department LIKE ?
                """;

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search =
                    "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);
            ps.setString(5, search);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Student student = new Student();

                student.setId(
                        rs.getInt("id"));

                student.setStudentId(
                        rs.getString("student_id"));

                student.setFirstName(
                        rs.getString("first_name"));

                student.setLastName(
                        rs.getString("last_name"));

                if (rs.getDate("dob") != null) {
                    student.setDob(
                            rs.getDate("dob")
                                    .toLocalDate());
                }

                student.setEmail(
                        rs.getString("email"));

                student.setPhone(
                        rs.getString("phone"));

                student.setDepartment(
                        rs.getString("department"));

                if (rs.getDate("enrollment_date") != null) {
                    student.setEnrollmentDate(
                            rs.getDate("enrollment_date")
                                    .toLocalDate());
                }

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
}