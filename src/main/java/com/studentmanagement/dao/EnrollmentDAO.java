package com.studentmanagement.dao;

import com.studentmanagement.model.Enrollment;
import java.util.List;

public interface EnrollmentDAO {

    void addEnrollment(Enrollment enrollment);

    Enrollment getEnrollmentById(int id);

    List<Enrollment> getAllEnrollments();

    List<Enrollment> getEnrollmentsByStudent(int studentId);
}