package com.codomax.studentapp;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {
    public int add(Student student) throws SQLException {
        String sql = "INSERT INTO students(name, email, department, marks) VALUES (?, ?, ?, ?)";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getDepartment());
            ps.setDouble(4, student.getMarks());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
            throw new SQLException("Student inserted, but generated ID was not returned.");
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, name, email, department, marks FROM students ORDER BY id";
        List<Student> students = new ArrayList<>();
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) students.add(map(rs));
        }
        return students;
    }

    public Optional<Student> findById(int id) throws SQLException {
        String sql = "SELECT id, name, email, department, marks FROM students WHERE id = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        }
    }

    public boolean update(Student student) throws SQLException {
        String sql = "UPDATE students SET name=?, email=?, department=?, marks=? WHERE id=?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getDepartment());
            ps.setDouble(4, student.getMarks());
            ps.setInt(5, student.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Demonstrates transaction handling: either all records are inserted or none are.
    public int addBatchTransaction(List<Student> students) throws SQLException {
        String sql = "INSERT INTO students(name, email, department, marks) VALUES (?, ?, ?, ?)";
        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (Student student : students) {
                    ps.setString(1, student.getName());
                    ps.setString(2, student.getEmail());
                    ps.setString(3, student.getDepartment());
                    ps.setDouble(4, student.getMarks());
                    ps.addBatch();
                }
                int[] results = ps.executeBatch();
                con.commit();
                return results.length;
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    private Student map(ResultSet rs) throws SQLException {
        return new Student(rs.getInt("id"), rs.getString("name"),
                rs.getString("email"), rs.getString("department"),
                rs.getDouble("marks"));
    }
}
