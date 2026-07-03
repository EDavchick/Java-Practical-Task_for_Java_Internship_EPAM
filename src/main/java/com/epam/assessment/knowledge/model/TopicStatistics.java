package com.epam.assessment.knowledge.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopicStatistics {
    private int askedQuestions;
    private int correctAnswers;

    @Override
    public String toString() {
        return " Asked: " + askedQuestions +
                ", Correct: " + correctAnswers +
                ", Percentage: " + formatPercentage(correctAnswers, askedQuestions) + "%\n";
    }

    private static int formatPercentage(int correctAnswers, int askedQuestions) {
        if (askedQuestions == 0) return 0;
        return Math.round((float) correctAnswers / askedQuestions * 100);
    }
}
