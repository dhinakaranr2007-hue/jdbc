package com.codomax.studentapp;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final StudentRepository REPO = new StudentRepository();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("     CODOMAX STUDENT MANAGEMENT");
        System.out.println("======================================");
        try (var ignored = Database.getConnection()) {
            System.out.println("MySQL connection successful.");
        } catch (SQLException ex) {
            System.out.println("Could not connect to MySQL: " + ex.getMessage());
            System.out.println("Check MySQL service, database/schema.sql and MYSQL_USER/MYSQL_PASSWORD.");
            return;
        }

        while (true) {
            showMenu();
            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAll();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> addSampleBatch();
                    case 0 -> {
                        System.out.println("Thank you. Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Select 0 to 6.");
                }
            } catch (SQLException ex) {
                System.out.println("Database error: " + ex.getMessage());
                if (ex.getErrorCode() == 1062) {
                    System.out.println("That email address already exists. Use a unique email.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--------------- MENU ---------------");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Insert two demo students (transaction)");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws SQLException {
        Student s = readStudentDetails();
        int id = REPO.add(s);
        System.out.println("Student added successfully. Generated ID: " + id);
    }

    private static void viewAll() throws SQLException {
        List<Student> students = REPO.findAll();
        printHeader();
        if (students.isEmpty()) System.out.println("No student records found.");
        else students.forEach(System.out::println);
    }

    private static void searchStudent() throws SQLException {
        int id = readInt("Enter student ID: ");
        var result = REPO.findById(id);
        if (result.isPresent()) {
            printHeader();
            System.out.println(result.get());
        } else System.out.println("Student not found.");
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Enter ID to update: ");
        if (REPO.findById(id).isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        Student details = readStudentDetails();
        Student updated = new Student(id, details.getName(), details.getEmail(),
                details.getDepartment(), details.getMarks());
        System.out.println(REPO.update(updated) ? "Student updated successfully." : "No changes made.");
    }

    private static void deleteStudent() throws SQLException {
        int id = readInt("Enter ID to delete: ");
        System.out.println(REPO.delete(id) ? "Student deleted successfully." : "Student not found.");
    }

    private static void addSampleBatch() throws SQLException {
        System.out.println("This inserts two sample records in one transaction.");
        String suffix = String.valueOf(System.currentTimeMillis());
        List<Student> batch = List.of(
                new Student("Demo Student One", "demo1-" + suffix + "@example.com", "CSE", 78),
                new Student("Demo Student Two", "demo2-" + suffix + "@example.com", "IT", 82)
        );
        int count = REPO.addBatchTransaction(batch);
        System.out.println(count + " records committed successfully.");
    }

    private static Student readStudentDetails() {
        System.out.print("Name: ");
        String name = SC.nextLine().trim();
        System.out.print("Email: ");
        String email = SC.nextLine().trim();
        System.out.print("Department: ");
        String department = SC.nextLine().trim();
        double marks = readDouble("Marks (0-100): ");

        if (name.isBlank() || department.isBlank()) throw new IllegalArgumentException("Name and department cannot be empty.");
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("Enter a valid email address.");
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be between 0 and 100.");
        return new Student(name, email, department, marks);
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(SC.nextLine().trim());
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(SC.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void printHeader() {
        System.out.printf("%-5s %-22s %-28s %-12s %6s%n", "ID", "NAME", "EMAIL", "DEPARTMENT", "MARKS");
        System.out.println("-".repeat(80));
    }
}
