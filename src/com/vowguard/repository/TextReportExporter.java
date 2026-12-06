package com.vowguard.repository;

import com.vowguard.interfaces.ReportExporter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class TextReportExporter implements ReportExporter {
    @Override
    public boolean export(String content, String filePath) {
        try {
            Files.writeString(Paths.get(filePath), content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}