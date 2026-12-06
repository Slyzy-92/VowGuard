package com.vowguard.interfaces;

import java.util.List;

public interface EvaluationCriterion {
    String getCategoryName();
    double getWeight();
    double evaluate(List<Integer> answers); // answers on a 1 (Safe) to 5 (Severe Red Flag) scale
}