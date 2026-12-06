package com.vowguard.assessment;

import com.vowguard.interfaces.EvaluationCriterion;
import com.vowguard.model.UserProfile;

import java.util.Collections;
import java.util.List;

public class IndividualAssessment extends BaseAssessment {
    private final UserProfile user;

    public IndividualAssessment(UserProfile user) {
        this.user = user;
    }

    @Override
    public double calculateScore() {
        double weightedSum = 0.0;
        double totalWeight = 0.0;

        for (EvaluationCriterion c : criteria) {
            List<Integer> ans = responses.getOrDefault(c.getCategoryName(), Collections.singletonList(1));
            weightedSum += c.evaluate(ans) * c.getWeight();
            totalWeight += c.getWeight();
        }
        return totalWeight == 0 ? 0.0 : (weightedSum / totalWeight);
    }

    public UserProfile getUser() {
        return user;
    }
}