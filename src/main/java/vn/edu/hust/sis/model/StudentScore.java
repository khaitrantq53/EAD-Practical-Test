package vn.edu.hust.sis.model;

import java.math.BigDecimal;

public class StudentScore {
    private int studentScoreId;
    private int studentId;
    private int subjectId;
    private BigDecimal score1;
    private BigDecimal score2;

    public StudentScore() {
    }

    public StudentScore(int studentScoreId, int studentId, int subjectId, BigDecimal score1, BigDecimal score2) {
        this.studentScoreId = studentScoreId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.score1 = score1;
        this.score2 = score2;
    }

    public int getStudentScoreId() {
        return studentScoreId;
    }

    public void setStudentScoreId(int studentScoreId) {
        this.studentScoreId = studentScoreId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public BigDecimal getScore1() {
        return score1;
    }

    public void setScore1(BigDecimal score1) {
        this.score1 = score1;
    }

    public BigDecimal getScore2() {
        return score2;
    }

    public void setScore2(BigDecimal score2) {
        this.score2 = score2;
    }
}
