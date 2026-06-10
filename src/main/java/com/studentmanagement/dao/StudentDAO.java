package com.studentmanagement.dao;

import com.studentmanagement.model.Student;
import java.util.List;

public interface StudentDAO {

    void addStudent(Student student);

    void updateStudent(Student student);

    void deleteStudent(int id);

    Student getStudentById(int id);

    List<Student> getAllStudents();

    List<Student> searchStudents(String keyword);
}