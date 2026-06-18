package vn.edu.hust.sis.dao;

import vn.edu.hust.sis.config.DatabaseConnection;
import vn.edu.hust.sis.model.StudentInformation;
import vn.edu.hust.sis.model.StudentScore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentScoreDao {
    public void insert(StudentScore score) throws SQLException {
        String sql = "INSERT INTO student_score_t (student_id, subject_id, score1, score2) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, score.getStudentId());
            statement.setInt(2, score.getSubjectId());
            statement.setBigDecimal(3, score.getScore1());
            statement.setBigDecimal(4, score.getScore2());
            statement.executeUpdate();
        }
    }

    public StudentScore findById(int studentScoreId) throws SQLException {
        String sql = """
                SELECT student_score_id, student_id, subject_id, score1, score2
                FROM student_score_t
                WHERE student_score_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentScoreId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new StudentScore(
                            resultSet.getInt("student_score_id"),
                            resultSet.getInt("student_id"),
                            resultSet.getInt("subject_id"),
                            resultSet.getBigDecimal("score1"),
                            resultSet.getBigDecimal("score2")
                    );
                }
            }
        }

        return null;
    }

    public void update(StudentScore score) throws SQLException {
        String sql = """
                UPDATE student_score_t
                SET student_id = ?, subject_id = ?, score1 = ?, score2 = ?
                WHERE student_score_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, score.getStudentId());
            statement.setInt(2, score.getSubjectId());
            statement.setBigDecimal(3, score.getScore1());
            statement.setBigDecimal(4, score.getScore2());
            statement.setInt(5, score.getStudentScoreId());
            statement.executeUpdate();
        }
    }

    public List<StudentInformation> findStudentInformation() throws SQLException {
        String sql = """
                SELECT ss.student_score_id,
                       st.student_code,
                       st.full_name,
                       sb.subject_name,
                       ss.score1,
                       ss.score2,
                       sb.credit
                FROM student_score_t ss
                JOIN student_t st ON st.student_id = ss.student_id
                JOIN subject_t sb ON sb.subject_id = ss.subject_id
                ORDER BY ss.student_score_id
                """;
        List<StudentInformation> rows = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                rows.add(new StudentInformation(
                        resultSet.getInt("student_score_id"),
                        resultSet.getString("student_code"),
                        resultSet.getString("full_name"),
                        resultSet.getString("subject_name"),
                        resultSet.getBigDecimal("score1"),
                        resultSet.getBigDecimal("score2"),
                        resultSet.getInt("credit")
                ));
            }
        }

        return rows;
    }
}
