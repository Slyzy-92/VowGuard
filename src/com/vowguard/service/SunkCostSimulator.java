package com.vowguard.service;

import java.text.NumberFormat;
import java.util.Locale;

public class SunkCostSimulator {

    public double calculateCancelCost(double budget, double nonRefundableDepositRatio) {
        return budget * nonRefundableDepositRatio;
    }

    public double projectFiveYearStressIndex(double riskScore) {
        return Math.min(100.0, riskScore * 1.35);
    }

    public String generateDecisionComparison(double budget, double depositRatio, double riskScore) {
        NumberFormat idr = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        double sunkLoss = calculateCancelCost(budget, depositRatio);
        double retainedSavings = budget - sunkLoss;
        double projectedStress = projectFiveYearStressIndex(riskScore);

        StringBuilder sb = new StringBuilder();
        sb.append("=== SIMULASI SUNK-COST VS. KESEJAHTERAAN JANGKA PANJANG ===\n\n");
        sb.append("1. OPSI A: Menunda / Membatalkan Pernikahan Sekarang ('Stop the Wedding')\n");
        sb.append("   • Estimasi Total Anggaran Nikah : ").append(idr.format(budget)).append("\n");
        sb.append("   • Kerugian DP Hangus (Sunk Cost): ").append(idr.format(sunkLoss)).append("\n");
        sb.append("   • Dana Terselamatkan            : ").append(idr.format(retainedSavings)).append("\n");
        sb.append("   • Masa Pemulihan Emosional      : 3–6 Bulan (Rasa tidak enak sosial sementara)\n\n");

        sb.append("2. OPSI B: Tetap Menikah Meski Red-Flag Tinggi\n");
        sb.append(String.format("   • Skor Risiko Saat Ini          : %.1f / 100\n", riskScore));
        sb.append(String.format("   • Proyeksi Indeks Stres 5 Tahun : %.1f / 100\n", projectedStress));
        sb.append("   • Risiko Jangka Panjang         : Biaya perceraian, trauma psikologis kronis, & beban finansial.\n\n");

        if (riskScore >= 60.0) {
            sb.append("KESIMPULAN: Membatalkan atau menunda sekarang menyelamatkan kesehatan mental Anda serta ").append(idr.format(retainedSavings)).append(". Jangan biarkan uang DP membeli penderitaan bertahun-tahun.");
        } else {
            sb.append("KESIMPULAN: Risiko tergolong terkendali, namun selesaikan poin yang ditandai melalui konseling pranikah sebelum melunasi vendor berikutnya.");
        }
        return sb.toString();
    }
}