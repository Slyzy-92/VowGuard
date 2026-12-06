package com.vowguard.repository;

import com.vowguard.interfaces.StorageRepository;
import com.vowguard.model.IncidentEntry;
import com.vowguard.model.UserProfile;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EncryptedFileRepository implements StorageRepository {
    private final Path storageDir;

    public EncryptedFileRepository(String dirName) {
        this.storageDir = Paths.get(dirName);
        try {
            Files.createDirectories(storageDir);
        } catch (IOException ignored) {}
    }

    @Override
    public void saveProfile(UserProfile profile) throws Exception {
        Path file = storageDir.resolve("profile_" + profile.getUserId() + ".dat");
        String raw = profile.getUserId() + "|" + profile.getName() + "|"
                + profile.getRelationshipMonths() + "|" + profile.getEstimatedWeddingBudget();
        Files.writeString(file, raw, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    @Override
    public void saveIncident(UserProfile user, IncidentEntry entry) throws Exception {
        Path file = storageDir.resolve("vault_" + user.getUserId() + ".enc");
        String cipherDesc = entry.encrypt(entry.getDescription(), user.getPin());
        String line = entry.getEntryId() + "|" + entry.getTimestamp().toString() + "|"
                + entry.getCategory() + "|" + entry.getSeverityScore() + "|" + cipherDesc + System.lineSeparator();
        Files.writeString(file, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    @Override
    public List<IncidentEntry> loadIncidents(UserProfile user) throws Exception {
        List<IncidentEntry> list = new ArrayList<>();
        Path file = storageDir.resolve("vault_" + user.getUserId() + ".enc");
        if (!Files.exists(file)) return list;

        for (String line : Files.readAllLines(file)) {
            if (line.isBlank()) continue;
            String[] parts = line.split("\\|", 5);
            if (parts.length == 5) {
                IncidentEntry temp = new IncidentEntry(parts[2], "", Integer.parseInt(parts[3]));
                String plainDesc = temp.decrypt(parts[4], user.getPin());
                list.add(new IncidentEntry(parts[0], LocalDateTime.parse(parts[1]), parts[2], plainDesc, Integer.parseInt(parts[3])));
            }
        }
        return list;
    }
}