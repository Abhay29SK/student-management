package com.studentmanagement;

import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM ");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudents();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    private static void addStudent() {

        try {

            Student student = new Student();

            System.out.print("Student ID: ");
            student.setStudentId(sc.nextLine());

            System.out.print("First Name: ");
            student.setFirstName(sc.nextLine());

            System.out.print("Last Name: ");
            student.setLastName(sc.nextLine());

            System.out.print("Date Of Birth (yyyy-mm-dd): ");
            student.setDob(LocalDate.parse(sc.nextLine()));

            System.out.print("Email: ");
            student.setEmail(sc.nextLine());

            System.out.print("Phone: ");
            student.setPhone(sc.nextLine());

            System.out.print("Department: ");
            student.setDepartment(sc.nextLine());

            System.out.print("Enrollment Date (yyyy-mm-dd): ");
            student.setEnrollmentDate(
                    LocalDate.parse(sc.nextLine()));

            studentService.addStudent(student);

        } catch (Exception e) {

            System.out.println("Invalid Input!");
        }
    }

    private static void viewStudents() {

        List<Student> students =
                studentService.getAllStudents();

        if (students.isEmpty()) {

            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for (Student s : students) {

            System.out.println(
                    "ID : " + s.getId()
                            + " | Student ID : " + s.getStudentId()
                            + " | Name : "
                            + s.getFirstName() + " "
                            + s.getLastName()
                            + " | Department : "
                            + s.getDepartment()
            );
        }
    }

    private static void searchStudents() {

        System.out.print("Enter Keyword: ");

        String keyword = sc.nextLine();

        List<Student> students =
                studentService.searchStudents(keyword);

        if (students.isEmpty()) {

            System.out.println("No Student Found!");
            return;
        }

        System.out.println("\n===== SEARCH RESULT =====");

        for (Student s : students) {

            System.out.println(
                    "ID : " + s.getId()
                            + " | Student ID : "
                            + s.getStudentId()
                            + " | Name : "
                            + s.getFirstName() + " "
                            + s.getLastName()
            );
        }
    }

    private static void deleteStudent() {

        try {

            System.out.print("Enter Student ID To Delete: ");

            int id =
                    Integer.parseInt(sc.nextLine());

            studentService.deleteStudent(id);

        } catch (Exception e) {

            System.out.println("Invalid ID!");
        }
    }
}