package vn.edu.hust.sis.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class GradeService {
    private GradeService() {
    }

    public static BigDecimal weightedScore(BigDecimal score1, BigDecimal score2) {
        BigDecimal first = score1.multiply(BigDecimal.valueOf(0.3));
        BigDecimal second = score2.multiply(BigDecimal.valueOf(0.7));
        return first.add(second).setScale(2, RoundingMode.HALF_UP);
    }

    public static String convertToGrade(BigDecimal score1, BigDecimal score2) {
        BigDecimal weighted = weightedScore(score1, score2);

        if (weighted.compareTo(BigDecimal.valueOf(8.0)) >= 0) {
            return "A";
        }
        if (weighted.compareTo(BigDecimal.valueOf(6.0)) >= 0) {
            return "B";
        }
        if (weighted.compareTo(BigDecimal.valueOf(4.0)) >= 0) {
            return "D";
        }
        return "F";
    }
}
