package com.vowguard.service;

import java.util.ArrayList;
import java.util.List;

public class PerspectiveReframer {

    public String reframeToThirdPerson(String rawIncident) {
        String normalized = rawIncident.trim()
                .replaceAll("(?i)\\btunangan saya\\b|\\bpasangan saya\\b|\\bpacar saya\\b|\\bdia\\b", "tunangannya")
                .replaceAll("(?i)\\bsaya\\b|\\baku\\b|\\bgua\\b|\\bgue\\b", "dia");

        return "SUDUT PANDANG SAHABAT TERDEKAT (REFLEKSI OBJEKTIF):\n"
             + "\"Bayangkan adik kandung atau sahabat terdekatmu datang sambil tertekan dan bercerita:\n"
             + "  '" + normalized + "'\n"
             + "Apakah kamu akan menyuruhnya tutup mata demi gengsi undangan yang sudah dicetak—atau kamu akan menyuruhnya melindungi diri sendiri?\"";
    }

    public List<String> detectGaslightingMarkers(String text) {
        List<String> flags = new ArrayList<>();
        String lower = text.toLowerCase();

        if (lower.contains("lebay") || lower.contains("baper") || lower.contains("sensitif") || lower.contains("berlebihan") || lower.contains("gila")) {
            flags.add("Invalidasi Perasaan / Gaslighting (Meremehkan emosi korban)");
        }
        if (lower.contains("password") || lower.contains("hp") || lower.contains("ponsel") || lower.contains("melarang") || lower.contains("tidak boleh") || lower.contains("ngatur")) {
            flags.add("Kontrol Koersif / Pengawasan Berlebihan");
        }
        if (lower.contains("teman") || lower.contains("keluarga") || lower.contains("sahabat") || lower.contains("sendirian") || lower.contains("menjauh")) {
            flags.add("Indikasi Isolasi Sosial (Menjauhkan dari support system)");
        }
        if (lower.contains("salahku") || lower.contains("salah saya") || lower.contains("minta maaf") || lower.contains("menyalahkan") || lower.contains("playing victim")) {
            flags.add("DARVO (Membalikkan Fakta & Menyalahkan Korban)");
        }
        if (lower.contains("uang") || lower.contains("gaji") || lower.contains("rekening") || lower.contains("utang") || lower.contains("hutang") || lower.contains("pinjol")) {
            flags.add("Kontrol atau Ketidakjujuran Finansial");
        }
        return flags;
    }
}