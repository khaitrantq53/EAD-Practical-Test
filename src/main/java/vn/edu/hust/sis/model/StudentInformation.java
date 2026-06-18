package vn.edu.hust.sis.model;

import java.math.BigDecimal;

public class StudentInformation {
    private int studentScoreId;
    private String studentCode;
    private String studentName;
    private String subjectName;
    private BigDecimal score1;
    private BigDecimal score2;
    private int credit;

    public StudentInformation(
            int studentScoreId,
            String studentCode,
            String studentName,
            String subjectName,
            BigDecimal score1,
            BigDecimal score2,
            int credit
    ) {
        this.studentScoreId = studentScoreId;
        this.studentCode = studentCode;
        this.studentName = studentName;
        this.subjectName = subjectName;
        this.score1 = score1;
        this.score2 = score2;
        this.credit = credit;
    }

    public int getStudentScoreId() {
        return studentScoreId;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public BigDecimal getScore1() {
        return score1;
    }

    public BigDecimal getScore2() {
        return score2;
    }

    public int getCredit() {
        return credit;
    }
}
