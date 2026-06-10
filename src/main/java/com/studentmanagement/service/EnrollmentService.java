package com.studentmanagement.service;

import com.studentmanagement.dao.EnrollmentDAO;
import com.studentmanagement.dao.impl.EnrollmentDAOImpl;
import com.studentmanagement.model.Enrollment;

import java.util.List;

public class EnrollmentService {

    private final EnrollmentDAO enrollmentDAO;

    public EnrollmentService() {
        enrollmentDAO = new EnrollmentDAOImpl();
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollmentDAO.addEnrollment(enrollment);
    }

    public Enrollment getEnrollmentById(int id) {
        return enrollmentDAO.getEnrollmentById(id);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentDAO.getAllEnrollments();
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        return enrollmentDAO.getEnrollmentsByStudent(studentId);
    }
}