package com.example.studentmanagement;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        try {
            Database.initialize();
            runMenu();
        } catch (SQLException exception) {
            System.out.println("Could not start the database: " + exception.getMessage());
        }
    }

    private static void runMenu() {
        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add student");
            System.out.println("2. List all students");
            System.out.println("3. Search students");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("0. Exit");

            String choice = readRequired("Choose an option: ");
            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> printStudents(studentDAO.findAll());
                    case "3" -> searchStudents();
                    case "4" -> updateStudent();
                    case "5" -> deleteStudent();
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Please choose a number from 0 to 5.");
                }
            } catch (SQLException exception) {
                if (exception.getMessage() != null && exception.getMessage().contains("UNIQUE")) {
                    System.out.println("That email address is already registered.");
                } else {
                    System.out.println("Database error: " + exception.getMessage());
                }
            }
        }
    }

    private static void addStudent() throws SQLException {
        System.out.println("\n--- Add Student ---");
        Student student = readStudentDetails();
        studentDAO.add(student);
        System.out.println("Student added successfully.");
        System.out.println("Saved student details:");
        printStudents(studentDAO.search(student.getEmail()));
    }

    private static void searchStudents() throws SQLException {
        String keyword = readRequired("Search by name, email, or course: ");
        List<Student> students = studentDAO.search(keyword);
        System.out.println("\nSearch results:");
        printStudents(students);
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Student ID to update: ");
        System.out.println("Enter the new details:");
        Student updatedStudent = readStudentDetails();
        boolean updated = studentDAO.update(id, updatedStudent);
        if (updated) {
            System.out.println("Student updated successfully.");
            System.out.println("Updated student details:");
            printStudents(studentDAO.search(updatedStudent.getEmail()));
        } else {
            System.out.println("Student ID not found. No student was updated.");
        }
    }

    private static void deleteStudent() throws SQLException {
        int id = readInt("Student ID to delete: ");
        boolean deleted = studentDAO.delete(id);
        System.out.println(deleted ? "Student deleted successfully. Use option 2 to view the remaining students."
            : "Student ID not found. No student was deleted.");
    }

    private static Student readStudentDetails() {
        String name = readRequired("Name: ");
        String email = readRequired("Email: ");
        String course = readRequired("Course: ");
        int age;
        do {
            age = readInt("Age (1-150): ");
            if (age < 1 || age > 150) {
                System.out.println("Age must be between 1 and 150.");
            }
        } while (age < 1 || age > 150);
        return new Student(name, email, course, age);
    }

    private static void printStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.printf("\n%-4s %-22s %-28s %-18s %s%n", "ID", "Name", "Email", "Course", "Age");
        System.out.println("-".repeat(78));
        students.forEach(System.out::println);
    }

    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field is required.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            String value = readRequired(prompt);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
