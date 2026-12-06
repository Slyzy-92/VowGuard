package com.vowguard.controller;

import com.vowguard.assessment.BaseAssessment;
import com.vowguard.assessment.CoupleAssessment;
import com.vowguard.interfaces.EvaluationCriterion;
import com.vowguard.interfaces.ReportExporter;
import com.vowguard.interfaces.StorageRepository;
import com.vowguard.model.AssessmentResult;
import com.vowguard.model.IncidentEntry;
import com.vowguard.model.UserProfile;
import com.vowguard.service.PerspectiveReframer;
import com.vowguard.service.SunkCostSimulator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VowGuardController {
    private final StorageRepository repository;
    private final ReportExporter exporter;
    private final PerspectiveReframer reframer;
    private final SunkCostSimulator simulator;

    public VowGuardController(StorageRepository repository, ReportExporter exporter) {
        this.repository = repository;
        this.exporter = exporter;
        this.reframer = new PerspectiveReframer();
        this.simulator = new SunkCostSimulator();
    }

    public void registerProfile(UserProfile user) throws Exception {
        repository.saveProfile(user);
    }

    public AssessmentResult runAssessment(BaseAssessment assessment) {
        double score = assessment.calculateScore();
        String level = assessment.getRiskLevel();
        List<String> flagged = new ArrayList<>();

        for (EvaluationCriterion c : assessment.getCriteria()) {
            double catScore = (assessment instanceof CoupleAssessment couple)
                    ? couple.evaluateCategory(c)
                    : c.evaluate(assessment.getResponses().getOrDefault(c.getCategoryName(), Collections.singletonList(1)));
            if (catScore >= 50.0) {
                flagged.add(c.getCategoryName());
            }
        }

        String guidance = score >= 65.0
                ? "Terdeteksi indikator peringatan kuat. Tunda komitmen pernikahan, diskusikan dengan keluarga/konselor terpercaya, atau hubungi layanan SAPA 129 (KemenPPPA)."
                : (score >= 35.0
                    ? "Terdeteksi gesekan sedang. Bahas aspek yang ditandai secara terbuka sebelum melangkah ke jenjang berikutnya."
                    : "Indikator selaras dengan komunikasi sehat, rasa aman emosional, dan saling menghargai.");

        return new AssessmentResult(score, level, flagged, guidance);
    }

    public String analyzeAndReframe(String rawText) {
        String reframed = reframer.reframeToThirdPerson(rawText);
        List<String> markers = reframer.detectGaslightingMarkers(rawText);
        String markerText = markers.isEmpty()
                ? "Deteksi Pola Psikologis: Tidak ditemukan kata kunci eksplisit (tetap evaluasi kenyamanan emosional Anda)."
                : "Indikator Pola Manipulatif / Red-Flag Terdeteksi:\n  • " + String.join("\n  • ", markers);
        return reframed + "\n\n" + markerText;
    }

    public String simulateDecision(UserProfile user, double depositRatio, double riskScore) {
        return simulator.generateDecisionComparison(user.getEstimatedWeddingBudget(), depositRatio, riskScore);
    }

    public void logIncident(UserProfile user, String category, String description, int severity) throws Exception {
        IncidentEntry entry = new IncidentEntry(category, description, severity);
        repository.saveIncident(user, entry);
    }

    public List<IncidentEntry> getIncidentHistory(UserProfile user) throws Exception {
        return repository.loadIncidents(user);
    }

    public boolean exportSummaryReport(UserProfile user, AssessmentResult lastResult, String filePath) {
        StringBuilder report = new StringBuilder();
        report.append("==========================================================\n");
        report.append("   VOWGUARD — RINGKASAN RAHASIA KESIAPAN PRANIKAH\n");
        report.append("   Selaras dengan UN SDG 5 (Kesetaraan Gender) & SDG 3\n");
        report.append("==========================================================\n");
        report.append("Nama Pengguna      : ").append(user.getName()).append("\n");
        report.append("Durasi Hubungan    : ").append(user.getRelationshipMonths()).append(" bulan\n\n");

        if (lastResult != null) {
            report.append(lastResult.formatAsReport()).append("\n");
        } else {
            report.append("Status Asesmen     : Belum dijalankan pada sesi ini.\n\n");
        }

        report.append("--- RIWAYAT CATATAN INSIDEN TERENKRIPSI ---\n");
        try {
            List<IncidentEntry> entries = repository.loadIncidents(user);
            if (entries.isEmpty()) {
                report.append("Belum ada catatan insiden.\n");
            } else {
                for (IncidentEntry e : entries) {
                    report.append(e.formatAsReport()).append("\n");
                }
            }
        } catch (Exception e) {
            report.append("Gagal mendekripsi catatan (periksa kembali PIN Anda).\n");
        }

        report.append("\nLayanan Bantuan Nasional: KemenPPPA SAPA 129 (Telepon 129 / WhatsApp 08111-129-129)\n");
        return exporter.export(report.toString(), filePath);
    }
}