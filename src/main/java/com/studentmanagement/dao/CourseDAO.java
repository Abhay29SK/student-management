package com.studentmanagement.dao;

import com.studentmanagement.model.Course;
import java.util.List;

public interface CourseDAO {

    void addCourse(Course course);

    void updateCourse(Course course);

    void deleteCourse(int id);

    Course getCourseById(int id);

    List<Course> getAllCourses();
}