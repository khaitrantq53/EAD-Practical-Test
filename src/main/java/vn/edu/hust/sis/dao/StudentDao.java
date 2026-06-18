package vn.edu.hust.sis.dao;

import vn.edu.hust.sis.config.DatabaseConnection;
import vn.edu.hust.sis.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    public void insert(Student student) throws SQLException {
        String sql = "INSERT INTO student_t (student_code, full_name, address) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getStudentCode());
            statement.setString(2, student.getFullName());
            statement.setString(3, student.getAddress());
            statement.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        String sql = "SELECT student_id, student_code, full_name, address FROM student_t ORDER BY student_id";
        List<Student> students = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                students.add(new Student(
                        resultSet.getInt("student_id"),
                        resultSet.getString("student_code"),
                        resultSet.getString("full_name"),
                        resultSet.getString("address")
                ));
            }
        }

        return students;
    }
}
