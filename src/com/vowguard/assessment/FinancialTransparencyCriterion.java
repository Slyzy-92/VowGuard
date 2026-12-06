package com.vowguard.assessment;

import com.vowguard.interfaces.EvaluationCriterion;
import java.util.List;

public class FinancialTransparencyCriterion implements EvaluationCriterion {
    @Override
    public String getCategoryName() { return "Transparansi & Kemandirian Finansial"; }

    @Override
    public double getWeight() { return 0.30; }

    @Override
    public double evaluate(List<Integer> answers) {
        double avg = answers.stream().mapToInt(Integer::intValue).average().orElse(1.0);
        return ((avg - 1.0) / 4.0) * 100.0;
    }
}