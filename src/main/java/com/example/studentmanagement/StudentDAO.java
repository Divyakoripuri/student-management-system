package com.example.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void add(Student student) throws SQLException {
        String sql = "INSERT INTO students (name, email, course, age) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            setStudentValues(statement, student);
            statement.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, name, email, course, age FROM students ORDER BY id";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            return readStudents(resultSet);
        }
    }

    public List<Student> search(String keyword) throws SQLException {
        String sql = """
                SELECT id, name, email, course, age FROM students
                WHERE lower(name) LIKE lower(?) OR lower(email) LIKE lower(?) OR lower(course) LIKE lower(?)
                ORDER BY id
                """;
        String searchValue = "%" + keyword + "%";
        try (Connection connection = Database.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, searchValue);
            statement.setString(2, searchValue);
            statement.setString(3, searchValue);
            try (ResultSet resultSet = statement.executeQuery()) {
                return readStudents(resultSet);
            }
        }
    }

    public boolean update(int id, Student student) throws SQLException {
        String sql = "UPDATE students SET name = ?, email = ?, course = ?, age = ? WHERE id = ?";
        try (Connection connection = Database.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            setStudentValues(statement, student);
            statement.setInt(5, id);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection connection = Database.connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    private void setStudentValues(PreparedStatement statement, Student student) throws SQLException {
        statement.setString(1, student.getName());
        statement.setString(2, student.getEmail());
        statement.setString(3, student.getCourse());
        statement.setInt(4, student.getAge());
    }

    private List<Student> readStudents(ResultSet resultSet) throws SQLException {
        List<Student> students = new ArrayList<>();
        while (resultSet.next()) {
            students.add(new Student(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getString("course"),
                    resultSet.getInt("age")));
        }
        return students;
    }
}
