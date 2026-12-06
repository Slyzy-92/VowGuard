package com.vowguard.assessment;

import com.vowguard.interfaces.EvaluationCriterion;
import com.vowguard.model.UserProfile;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CoupleAssessment extends BaseAssessment {
    private final UserProfile userA;
    private final UserProfile userB;
    private final Map<String, List<Integer>> partnerBResponses = new HashMap<>();

    public CoupleAssessment(UserProfile userA, UserProfile userB) {
        this.userA = userA;
        this.userB = userB;
    }

    public void setPartnerBResponses(String categoryName, List<Integer> answers) {
        partnerBResponses.put(categoryName, answers);
    }

    public double evaluateCategory(EvaluationCriterion c) {
        double scoreA = c.evaluate(responses.getOrDefault(c.getCategoryName(), Collections.singletonList(1)));
        double scoreB = c.evaluate(partnerBResponses.getOrDefault(c.getCategoryName(), Collections.singletonList(1)));
        double combined = ((scoreA + scoreB) / 2.0) + (Math.abs(scoreA - scoreB) * 0.25);
        return Math.min(100.0, combined);
    }

    public double calculateAlignmentGap() {
        if (criteria.isEmpty()) return 0.0;
        double totalGap = 0.0;
        for (EvaluationCriterion c : criteria) {
            double scoreA = c.evaluate(responses.getOrDefault(c.getCategoryName(), Collections.singletonList(1)));
            double scoreB = c.evaluate(partnerBResponses.getOrDefault(c.getCategoryName(), Collections.singletonList(1)));
            totalGap += Math.abs(scoreA - scoreB);
        }
        return totalGap / criteria.size();
    }

    @Override
    public double calculateScore() {
        double weightedSum = 0.0;
        double totalWeight = 0.0;

        for (EvaluationCriterion c : criteria) {
            weightedSum += evaluateCategory(c) * c.getWeight();
            totalWeight += c.getWeight();
        }
        return totalWeight == 0 ? 0.0 : (weightedSum / totalWeight);
    }

    public UserProfile getUserA() { return userA; }
    public UserProfile getUserB() { return userB; }
}