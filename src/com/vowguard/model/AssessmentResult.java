package com.vowguard.model;

import com.vowguard.interfaces.Exportable;
import java.util.Collections;
import java.util.List;

public class AssessmentResult implements Exportable {
    private final double totalRiskScore;
    private final String riskStatus;
    private final List<String> flaggedCategories;
    private final String recommendation;

    // Constructor sesuai UML Class Diagram (3 parameter)
    public AssessmentResult(double totalRiskScore, String riskStatus, List<String> flaggedCategories) {
        this(totalRiskScore, riskStatus, flaggedCategories, "Evaluasi hasil bersama pasangan atau konselor pranikah.");
    }

    // Constructor lengkap dengan rekomendasi spesifik (4 parameter)
    public AssessmentResult(double totalRiskScore, String riskStatus, List<String> flaggedCategories, String recommendation) {
        this.totalRiskScore = totalRiskScore;
        this.riskStatus = (riskStatus != null) ? riskStatus : "Tidak Diketahui";
        this.flaggedCategories = (flaggedCategories != null) ? List.copyOf(flaggedCategories) : Collections.emptyList();
        this.recommendation = (recommendation != null) ? recommendation : "-";
    }

    public double getTotalRiskScore() { return totalRiskScore; }
    public String getRiskStatus() { return riskStatus; }
    public List<String> getFlaggedCategories() { return flaggedCategories; }
    public String getRecommendation() { return recommendation; }

    @Override
    public String formatAsReport() {
        String nl = System.lineSeparator();
        StringBuilder sb = new StringBuilder();
        sb.append("=== HASIL ASESMEN KESIAPAN & RED-FLAG PRANIKAH (VOWGUARD) ===").append(nl);
        sb.append(String.format("Skor Risiko Komposit : %.1f / 100.0", totalRiskScore)).append(nl);
        sb.append("Klasifikasi Risiko   : ").append(riskStatus).append(nl);
        sb.append("Aspek Bermasalah     : ").append(flaggedCategories.isEmpty() ? "Tidak ada" : String.join(", ", flaggedCategories)).append(nl);
        sb.append("Rekomendasi          : ").append(recommendation).append(nl);
        return sb.toString();
    }
}