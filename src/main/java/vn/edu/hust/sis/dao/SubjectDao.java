package vn.edu.hust.sis.dao;

import vn.edu.hust.sis.config.DatabaseConnection;
import vn.edu.hust.sis.model.Subject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubjectDao {
    public List<Subject> findAll() throws SQLException {
        String sql = "SELECT subject_id, subject_code, subject_name, credit FROM subject_t ORDER BY subject_id";
        List<Subject> subjects = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                subjects.add(new Subject(
                        resultSet.getInt("subject_id"),
                        resultSet.getString("subject_code"),
                        resultSet.getString("subject_name"),
                        resultSet.getInt("credit")
                ));
            }
        }

        return subjects;
    }
}
