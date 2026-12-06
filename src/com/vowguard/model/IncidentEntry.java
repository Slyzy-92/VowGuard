package com.vowguard.model;

import com.vowguard.interfaces.Encryptable;
import com.vowguard.interfaces.Exportable;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.UUID;

public class IncidentEntry implements Encryptable, Exportable {
    private final String entryId;
    private final LocalDateTime timestamp;
    private final String category;
    private final String description;
    private final int severityScore; // 1-10

    public IncidentEntry(String category, String description, int severityScore) {
        this.entryId = UUID.randomUUID().toString().substring(0, 8);
        this.timestamp = LocalDateTime.now();
        this.category = category;
        this.description = description;
        this.severityScore = severityScore;
    }

    public IncidentEntry(String entryId, LocalDateTime timestamp, String category, String description, int severityScore) {
        this.entryId = entryId;
        this.timestamp = timestamp;
        this.category = category;
        this.description = description;
        this.severityScore = severityScore;
    }

    @Override
    public String encrypt(String plainText, String key) {
        byte[] data = plainText.getBytes(StandardCharsets.UTF_8);
        byte[] k = key.getBytes(StandardCharsets.UTF_8);
        byte[] out = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            out[i] = (byte) (data[i] ^ k[i % k.length]);
        }
        return Base64.getEncoder().encodeToString(out);
    }

    @Override
    public String decrypt(String cipherText, String key) {
        byte[] data = Base64.getDecoder().decode(cipherText);
        byte[] k = key.getBytes(StandardCharsets.UTF_8);
        byte[] out = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            out[i] = (byte) (data[i] ^ k[i % k.length]);
        }
        return new String(out, StandardCharsets.UTF_8);
    }

    @Override
    public String formatAsReport() {
        String timeStr = timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return String.format("[%s] (%s | Severity %d/10): %s", timeStr, category, severityScore, description);
    }

    public String getEntryId() { return entryId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public int getSeverityScore() { return severityScore; }
}