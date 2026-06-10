package com.studentmanagement.service;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.dao.impl.CourseDAOImpl;
import com.studentmanagement.model.Course;

import java.util.List;

public class CourseService {

    private final CourseDAO courseDAO;

    public CourseService() {
        courseDAO = new CourseDAOImpl();
    }

    public void addCourse(Course course) {
        courseDAO.addCourse(course);
    }

    public void updateCourse(Course course) {
        courseDAO.updateCourse(course);
    }

    public void deleteCourse(int id) {
        courseDAO.deleteCourse(id);
    }

    public Course getCourseById(int id) {
        return courseDAO.getCourseById(id);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }
}