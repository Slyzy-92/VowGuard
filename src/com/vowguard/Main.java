package com.vowguard;

import com.vowguard.controller.VowGuardController;
import com.vowguard.interfaces.ReportExporter;
import com.vowguard.interfaces.StorageRepository;
import com.vowguard.repository.EncryptedFileRepository;
import com.vowguard.repository.TextReportExporter;
import com.vowguard.ui.VowGuardFrame;

import javax.swing.*;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
                System.err.println("Peringatan: Gagal memuat tema sistem, menggunakan tema default. " + e.getMessage());
            }

            try {
                String dataPath = Paths.get(System.getProperty("user.home"), "vowguard_data").toString();
                StorageRepository repository = new EncryptedFileRepository(dataPath);
                ReportExporter exporter = new TextReportExporter();
                VowGuardController controller = new VowGuardController(repository, exporter);

                new VowGuardFrame(controller).setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Gagal menjalankan aplikasi VowGuard: " + e.getMessage(),
                        "Kesalahan Startup",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}