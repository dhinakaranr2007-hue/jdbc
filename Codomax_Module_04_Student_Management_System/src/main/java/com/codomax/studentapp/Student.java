package com.codomax.studentapp;

public class Student {
    private final int id;
    private final String name;
    private final String email;
    private final String department;
    private final double marks;

    public Student(int id, String name, String email, String department, double marks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.marks = marks;
    }

    public Student(String name, String email, String department, double marks) {
        this(0, name, email, department, marks);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return String.format("%-5d %-22s %-28s %-12s %6.2f",
                id, name, email, department, marks);
    }
}
