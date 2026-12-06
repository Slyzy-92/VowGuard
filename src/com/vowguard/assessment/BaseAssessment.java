package com.vowguard.assessment;

import com.vowguard.interfaces.EvaluationCriterion;
import com.vowguard.interfaces.Scorable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseAssessment implements Scorable {
    protected final List<EvaluationCriterion> criteria = new ArrayList<>();
    protected final Map<String, List<Integer>> responses = new HashMap<>();

    public void addCriterion(EvaluationCriterion criterion) {
        criteria.add(criterion);
    }

    public void setResponses(String categoryName, List<Integer> answers) {
        responses.put(categoryName, answers);
    }

    public List<EvaluationCriterion> getCriteria() {
        return criteria;
    }

    public Map<String, List<Integer>> getResponses() {
        return responses;
    }

    @Override
    public String getRiskLevel() {
        double score = calculateScore();
        if (score >= 65.0) return "RISIKO TINGGI — Tunda Pernikahan & Cari Konseling Objektif";
        if (score >= 35.0) return "RISIKO SEDANG — Batasan & Komunikasi Perlu Dibahas Ulang";
        return "RISIKO RENDAH — Komunikasi Sehat & Saling Menghargai";
    }
}