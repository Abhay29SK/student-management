package com.studentmanagement.dao.impl;

import com.studentmanagement.config.DatabaseConfig;
import com.studentmanagement.dao.EnrollmentDAO;
import com.studentmanagement.model.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAOImpl implements EnrollmentDAO {

    @Override
    public void addEnrollment(Enrollment enrollment) {

        String sql = """
                INSERT INTO enrollments
                (student_id, course_id, enrollment_date)
                VALUES (?, ?, ?)
                """;

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, enrollment.getStudentId());
            ps.setInt(2, enrollment.getCourseId());

            ps.setDate(
                    3,
                    Date.valueOf(
                            enrollment.getEnrollmentDate()
                    )
            );

            ps.executeUpdate();

            System.out.println("Enrollment Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Enrollment getEnrollmentById(int id) {

        String sql =
                "SELECT * FROM enrollments WHERE id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Enrollment enrollment =
                        new Enrollment();

                enrollment.setId(rs.getInt("id"));
                enrollment.setStudentId(
                        rs.getInt("student_id"));

                enrollment.setCourseId(
                        rs.getInt("course_id"));

                enrollment.setEnrollmentDate(
                        rs.getDate("enrollment_date")
                                .toLocalDate());

                return enrollment;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Enrollment> getAllEnrollments() {

        List<Enrollment> enrollments =
                new ArrayList<>();

        String sql =
                "SELECT * FROM enrollments";

        try (Connection con = DatabaseConfig.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Enrollment enrollment =
                        new Enrollment();

                enrollment.setId(rs.getInt("id"));
                enrollment.setStudentId(
                        rs.getInt("student_id"));

                enrollment.setCourseId(
                        rs.getInt("course_id"));

                enrollment.setEnrollmentDate(
                        rs.getDate("enrollment_date")
                                .toLocalDate());

                enrollments.add(enrollment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return enrollments;
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(int studentId) {

        List<Enrollment> enrollments =
                new ArrayList<>();

        String sql =
                "SELECT * FROM enrollments WHERE student_id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Enrollment enrollment =
                        new Enrollment();

                enrollment.setId(rs.getInt("id"));
                enrollment.setStudentId(
                        rs.getInt("student_id"));

                enrollment.setCourseId(
                        rs.getInt("course_id"));

                enrollment.setEnrollmentDate(
                        rs.getDate("enrollment_date")
                                .toLocalDate());

                enrollments.add(enrollment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return enrollments;
    }
}