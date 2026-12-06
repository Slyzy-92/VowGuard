package com.vowguard.ui;

import com.vowguard.assessment.*;
import com.vowguard.controller.VowGuardController;
import com.vowguard.model.AssessmentResult;
import com.vowguard.model.IncidentEntry;
import com.vowguard.model.UserProfile;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class VowGuardFrame extends JFrame {
    private final VowGuardController controller;
    private UserProfile currentUser;
    private AssessmentResult latestResult;

    // Modern Color Palette (Slate Navy + Rose Crimson + Soft Surface)
    private static final Color BG_CANVAS     = new Color(241, 245, 249); // #F1F5F9
    private static final Color CARD_BG       = Color.WHITE;
    private static final Color CARD_BORDER   = new Color(203, 213, 225); // #CBD5E1
    private static final Color HEADER_BG     = new Color(15, 23, 42);    // #0F172A
    private static final Color ACCENT_ROSE   = new Color(225, 29, 72);   // #E11D48
    private static final Color ACCENT_BLUE   = new Color(37, 99, 235);   // #2563EB
    private static final Color ACCENT_TEAL   = new Color(13, 148, 136);  // #0D9488
    private static final Color TEXT_PRIMARY  = new Color(30, 41, 59);    // #1E293B
    private static final Color TEXT_MUTED    = new Color(100, 116, 139); // #64748B

    private static final Font FONT_TITLE     = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_SUBTITLE  = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_SECTION   = new Font("Segoe UI", Font.BOLD, 15);
    private static final Font FONT_BODY      = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BOLD      = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_MONO      = new Font("Consolas", Font.PLAIN, 13);

    private JLabel footerUserLabel;

    public VowGuardFrame(VowGuardController controller) {
        this.controller = controller;
        this.currentUser = new UserProfile("usr01", "Pengguna Tamu", 18, 50000000, "1234");

        setTitle("VowGuard — Sistem Evaluasi Kesiapan & Red-Flag Pranikah");
        setSize(980, 720);
        setMinimumSize(new Dimension(900, 660));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_CANVAS);

        add(buildHeaderBanner(), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(FONT_BOLD);
        tabs.setBackground(CARD_BG);
        tabs.setForeground(TEXT_PRIMARY);
        tabs.setBorder(new EmptyBorder(10, 16, 8, 16));

        tabs.addTab("  1. Profil & PIN Brankas  ", buildProfileTab());
        tabs.addTab("  2. Diagnostik Red-Flag  ", buildAssessmentTab());
        tabs.addTab("  3. Sudut Pandang Sahabat  ", buildReframerTab());
        tabs.addTab("  4. Simulasi Sunk-Cost  ", buildSimulatorTab());
        tabs.addTab("  5. Brankas & Ekspor Laporan  ", buildVaultTab());

        add(tabs, BorderLayout.CENTER);
        add(buildFooterBar(), BorderLayout.SOUTH);
    }

    private JPanel buildHeaderBanner() {
        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(HEADER_BG);
        banner.setBorder(new EmptyBorder(16, 24, 16, 24));

        JPanel left = new JPanel(new GridLayout(2, 1, 0, 4));
        left.setOpaque(false);

        JLabel title = new JLabel("VOWGUARD  |  Pre-Marital Red-Flag & Readiness System");
        title.setFont(FONT_TITLE);
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Mencegah Kekerasan Psikologis & Tekanan Sunk-Cost Sebelum Pernikahan  •  Selaras UN SDG 5");
        subtitle.setFont(FONT_SUBTITLE);
        subtitle.setForeground(new Color(148, 163, 184));

        left.add(title);
        left.add(subtitle);

        JLabel badge = new JLabel("  SDG 5 • GENDER EQUALITY  ");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(Color.WHITE);
        badge.setBackground(ACCENT_ROSE);
        badge.setOpaque(true);
        badge.setBorder(new EmptyBorder(6, 10, 6, 10));

        JPanel rightWrap = new JPanel(new GridBagLayout());
        rightWrap.setOpaque(false);
        rightWrap.add(badge);

        banner.add(left, BorderLayout.CENTER);
        banner.add(rightWrap, BorderLayout.EAST);
        return banner;
    }

    private JPanel buildFooterBar() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(226, 232, 240));
        footer.setBorder(new EmptyBorder(8, 20, 8, 20));

        footerUserLabel = new JLabel("Profil Aktif: Pengguna Tamu  |  PIN Default: 1234  |  Enkripsi Brankas: Aktif");
        footerUserLabel.setFont(FONT_SUBTITLE);
        footerUserLabel.setForeground(TEXT_PRIMARY);

        JLabel helpline = new JLabel("Bantuan Darurat KemenPPPA SAPA 129: Telp 129 / WA 08111-129-129");
        helpline.setFont(new Font("Segoe UI", Font.BOLD, 11));
        helpline.setForeground(ACCENT_ROSE);

        footer.add(footerUserLabel, BorderLayout.WEST);
        footer.add(helpline, BorderLayout.EAST);
        return footer;
    }

    private JPanel createCardPanel(String heading, String description) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(CARD_BORDER, 1, true),
                new EmptyBorder(18, 22, 18, 22)
        ));

        JPanel top = new JPanel(new GridLayout(2, 1, 0, 2));
        top.setOpaque(false);
        JLabel h = new JLabel(heading);
        h.setFont(FONT_SECTION);
        h.setForeground(TEXT_PRIMARY);

        JLabel d = new JLabel(description);
        d.setFont(FONT_SUBTITLE);
        d.setForeground(TEXT_MUTED);

        top.add(h);
        top.add(d);
        card.add(top, BorderLayout.NORTH);
        return card;
    }

    private JButton styleButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 18, 10, 18));
        return btn;
    }

    private void styleField(JComponent field) {
        field.setFont(FONT_BODY);
        field.setBorder(new CompoundBorder(
                new LineBorder(CARD_BORDER, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
    }

    private JTextArea createStyledOutput(int rows) {
        JTextArea area = new JTextArea(rows, 45);
        area.setEditable(false);
        area.setFont(FONT_MONO);
        area.setBackground(new Color(248, 250, 252));
        area.setForeground(TEXT_PRIMARY);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(12, 14, 12, 14));
        return area;
    }

    private JPanel buildProfileTab() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(BG_CANVAS);

        JPanel card = createCardPanel(
                "Pengaturan Profil & Kunci Enkripsi Brankas",
                "Data anggaran dan durasi hubungan digunakan untuk simulasi risiko; PIN mengunci catatan insiden Anda."
        );
        card.setPreferredSize(new Dimension(560, 360));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 6, 8, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField nameField = new JTextField("Nadia", 22);
        JTextField monthsField = new JTextField("24", 22);
        JTextField budgetField = new JTextField("75000000", 22);
        JPasswordField pinField = new JPasswordField("1234", 22);

        styleField(nameField);
        styleField(monthsField);
        styleField(budgetField);
        styleField(pinField);

        JLabel statusLabel = new JLabel("Status: Menggunakan profil tamu bawaan.");
        statusLabel.setFont(FONT_SUBTITLE);
        statusLabel.setForeground(ACCENT_BLUE);

        String[] labels = {
            "Nama / Inisial Anda:",
            "Durasi Hubungan (Bulan):",
            "Estimasi Anggaran Pernikahan (Rp):",
            "PIN Enkripsi Brankas:"
        };
        JComponent[] inputs = { nameField, monthsField, budgetField, pinField };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0.4;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(FONT_BOLD);
            lbl.setForeground(TEXT_PRIMARY);
            form.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 0.6;
            form.add(inputs[i], gbc);
        }

        JButton saveBtn = styleButton("Simpan & Kunci Profil", ACCENT_BLUE);
        saveBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                int months = Integer.parseInt(monthsField.getText().trim());
                double budget = Double.parseDouble(budgetField.getText().trim());
                String pin = new String(pinField.getPassword()).trim();
                if (name.isEmpty() || pin.isEmpty()) throw new IllegalArgumentException("Nama dan PIN wajib diisi.");

                currentUser = new UserProfile(name.toLowerCase().replaceAll("\\s+", "_"), name, months, budget, pin);
                controller.registerProfile(currentUser);
                statusLabel.setText("Tersimpan & Terenkripsi untuk: " + name + " (" + months + " bulan)");
                footerUserLabel.setText("Profil Aktif: " + name + "  |  Anggaran: Rp " + String.format("%,.0f", budget) + "  |  Enkripsi Brankas: Aktif");
                JOptionPane.showMessageDialog(this, "Profil berhasil disimpan dan brankas terkunci dengan PIN Anda!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input tidak valid: " + ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
            }
        });

        gbc.gridx = 1; gbc.gridy = 4;
        form.add(saveBtn, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        form.add(statusLabel, gbc);

        card.add(form, BorderLayout.CENTER);
        wrapper.add(card);
        return wrapper;
    }

    private JPanel buildAssessmentTab() {
        JPanel wrapper = new JPanel(new BorderLayout(12, 12));
        wrapper.setBackground(BG_CANVAS);
        wrapper.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel card = createCardPanel(
                "Diagnostik Perilaku & Batasan Pranikah (Bobot Kriteria SOLID)",
                "Jawab secara jujur berdasarkan pola perilaku nyata selama 6 bulan terakhir."
        );

        JPanel modeBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        modeBar.setBackground(new Color(248, 250, 252));
        modeBar.setBorder(new LineBorder(CARD_BORDER, 1, true));

        JComboBox<String> modeBox = new JComboBox<>(new String[]{
            "Mode Individu (Refleksi Pribadi)",
            "Mode Pasangan (Uji Keselarasan & Selisih Persepsi)"
        });
        modeBox.setFont(FONT_BODY);
        JLabel modeLbl = new JLabel("Mode Evaluasi:");
        modeLbl.setFont(FONT_BOLD);
        modeBar.add(modeLbl);
        modeBar.add(modeBox);

        JPanel form = new JPanel(new GridLayout(6, 2, 12, 8));
        form.setOpaque(false);
        String[] scale = {
            "1 — Tidak Pernah (Sehat)",
            "2 — Jarang",
            "3 — Kadang-kadang",
            "4 — Sering (Peringatan)",
            "5 — Selalu (Red Flag Berat)"
        };

        String[] questions = {
            "1. Meremehkan perasaan Anda ('lebay' / gaslighting):",
            "2. Emosi meledak atau mendiamkan (silent treatment):",
            "3. Menyembunyikan utang/penghasilan atau mengatur uang Anda:",
            "4. Memaksakan keputusan finansial secara sepihak:",
            "5. Melarang bertemu sahabat atau keluarga dekat:",
            "6. Memeriksa ponsel/akun tanpa izin & melanggar batasan:"
        };

        @SuppressWarnings("unchecked")
        JComboBox<String>[] boxes = new JComboBox[6];
        for (int i = 0; i < 6; i++) {
            JLabel qLbl = new JLabel(questions[i]);
            qLbl.setFont(FONT_BODY);
            qLbl.setForeground(TEXT_PRIMARY);
            boxes[i] = new JComboBox<>(scale);
            boxes[i].setFont(FONT_BODY);
            form.add(qLbl);
            form.add(boxes[i]);
        }

        JTextArea output = createStyledOutput(6);
        output.setText("Pilih jawaban di atas lalu klik 'Hitung Skor Risiko Pranikah' untuk melihat hasil analisis.");

        JButton evalBtn = styleButton("Hitung Skor Risiko Pranikah", ACCENT_ROSE);
        evalBtn.addActionListener(e -> {
            EmotionalSafetyCriterion emo = new EmotionalSafetyCriterion();
            FinancialTransparencyCriterion fin = new FinancialTransparencyCriterion();
            BoundaryRespectCriterion bnd = new BoundaryRespectCriterion();

            BaseAssessment assessment;
            String extraNote = "";

            if (modeBox.getSelectedIndex() == 1) {
                UserProfile partnerB = new UserProfile("partner_b", "Pasangan", currentUser.getRelationshipMonths(), currentUser.getEstimatedWeddingBudget(), currentUser.getPin());
                CoupleAssessment couple = new CoupleAssessment(currentUser, partnerB);
                couple.addCriterion(emo);
                couple.addCriterion(fin);
                couple.addCriterion(bnd);

                couple.setResponses(emo.getCategoryName(), Arrays.asList(boxes[0].getSelectedIndex() + 1, boxes[1].getSelectedIndex() + 1));
                couple.setResponses(fin.getCategoryName(), Arrays.asList(boxes[2].getSelectedIndex() + 1, boxes[3].getSelectedIndex() + 1));
                couple.setResponses(bnd.getCategoryName(), Arrays.asList(boxes[4].getSelectedIndex() + 1, boxes[5].getSelectedIndex() + 1));

                couple.setPartnerBResponses(emo.getCategoryName(), Arrays.asList(1, 2));
                couple.setPartnerBResponses(fin.getCategoryName(), Arrays.asList(1, 1));
                couple.setPartnerBResponses(bnd.getCategoryName(), Arrays.asList(1, 2));

                extraNote = String.format("Selisih Persepsi Pasangan (Alignment Gap): %.1f%%\n", couple.calculateAlignmentGap());
                assessment = couple;
            } else {
                IndividualAssessment indiv = new IndividualAssessment(currentUser);
                indiv.addCriterion(emo);
                indiv.addCriterion(fin);
                indiv.addCriterion(bnd);

                indiv.setResponses(emo.getCategoryName(), Arrays.asList(boxes[0].getSelectedIndex() + 1, boxes[1].getSelectedIndex() + 1));
                indiv.setResponses(fin.getCategoryName(), Arrays.asList(boxes[2].getSelectedIndex() + 1, boxes[3].getSelectedIndex() + 1));
                indiv.setResponses(bnd.getCategoryName(), Arrays.asList(boxes[4].getSelectedIndex() + 1, boxes[5].getSelectedIndex() + 1));
                assessment = indiv;
            }

            latestResult = controller.runAssessment(assessment);
            output.setText(latestResult.formatAsReport() + extraNote);
        });

        JPanel centerBody = new JPanel(new BorderLayout(0, 10));
        centerBody.setOpaque(false);
        centerBody.add(modeBar, BorderLayout.NORTH);
        centerBody.add(form, BorderLayout.CENTER);
        centerBody.add(evalBtn, BorderLayout.SOUTH);

        card.add(centerBody, BorderLayout.CENTER);
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(new LineBorder(CARD_BORDER, 1, true));
        card.add(scroll, BorderLayout.SOUTH);

        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildReframerTab() {
        JPanel wrapper = new JPanel(new BorderLayout(12, 12));
        wrapper.setBackground(BG_CANVAS);
        wrapper.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel card = createCardPanel(
                "Refleksi Sudut Pandang Sahabat & Detektor Pola Manipulatif",
                "Ubah cerita pribadi ke sudut pandang orang ketiga untuk memutus bias emosional dan mendeteksi tanda gaslighting."
        );

        JTextArea inputArea = new JTextArea("Tunangan saya marah besar saat saya bertemu teman kuliah, bilang saya terlalu baper dan tidak boleh pergi sendirian.", 4, 45);
        inputArea.setFont(FONT_BODY);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        inputArea.setBorder(new EmptyBorder(10, 12, 10, 12));

        JTextArea resultArea = createStyledOutput(10);
        resultArea.setFont(FONT_BODY);
        resultArea.setText("Hasil reframing objektif dan deteksi kata kunci manipulatif akan muncul di sini...");

        JButton reframeBtn = styleButton("Analisis dari Sudut Pandang Sahabat", ACCENT_BLUE);
        reframeBtn.addActionListener(e -> resultArea.setText(controller.analyzeAndReframe(inputArea.getText())));

        JPanel top = new JPanel(new BorderLayout(0, 8));
        top.setOpaque(false);
        JScrollPane inScroll = new JScrollPane(inputArea);
        inScroll.setBorder(new LineBorder(CARD_BORDER, 1, true));
        top.add(inScroll, BorderLayout.CENTER);
        top.add(reframeBtn, BorderLayout.SOUTH);

        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setOpaque(false);
        body.add(top, BorderLayout.NORTH);
        JScrollPane outScroll = new JScrollPane(resultArea);
        outScroll.setBorder(new LineBorder(CARD_BORDER, 1, true));
        body.add(outScroll, BorderLayout.CENTER);

        card.add(body, BorderLayout.CENTER);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildSimulatorTab() {
        JPanel wrapper = new JPanel(new BorderLayout(12, 12));
        wrapper.setBackground(BG_CANVAS);
        wrapper.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel card = createCardPanel(
                "Simulator Sunk-Cost vs. Kesejahteraan 5 Tahun ke Depan",
                "Bandingkan kerugian DP pernikahan hari ini melawan biaya psikologis dan finansial jangka panjang."
        );

        JPanel controls = new JPanel(new BorderLayout(12, 0));
        controls.setBackground(new Color(248, 250, 252));
        controls.setBorder(new CompoundBorder(
                new LineBorder(CARD_BORDER, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));

        JSlider depositSlider = new JSlider(0, 100, 30);
        depositSlider.setOpaque(false);
        depositSlider.setMajorTickSpacing(25);
        depositSlider.setPaintTicks(true);
        depositSlider.setPaintLabels(true);
        depositSlider.setFont(FONT_SUBTITLE);

        JLabel sliderLbl = new JLabel("Persentase DP Vendor Hangus (%):");
        sliderLbl.setFont(FONT_BOLD);

        JButton simBtn = styleButton("Jalankan Simulasi Keputusan", ACCENT_TEAL);

        controls.add(sliderLbl, BorderLayout.WEST);
        controls.add(depositSlider, BorderLayout.CENTER);
        controls.add(simBtn, BorderLayout.EAST);

        JTextArea simOutput = createStyledOutput(14);
        simOutput.setText("Geser persentase DP hangus di atas lalu klik 'Jalankan Simulasi Keputusan'.");

        simBtn.addActionListener(e -> {
            double risk = (latestResult != null) ? latestResult.getTotalRiskScore() : 70.0;
            double ratio = depositSlider.getValue() / 100.0;
            simOutput.setText(controller.simulateDecision(currentUser, ratio, risk));
        });

        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setOpaque(false);
        body.add(controls, BorderLayout.NORTH);
        JScrollPane outScroll = new JScrollPane(simOutput);
        outScroll.setBorder(new LineBorder(CARD_BORDER, 1, true));
        body.add(outScroll, BorderLayout.CENTER);

        card.add(body, BorderLayout.CENTER);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildVaultTab() {
        JPanel wrapper = new JPanel(new BorderLayout(12, 12));
        wrapper.setBackground(BG_CANVAS);
        wrapper.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel card = createCardPanel(
                "Brankas Catatan Insiden Terenkripsi & Ekspor Laporan Konselor",
                "Setiap entri dienkripsi menggunakan PIN profil Anda agar aman dari akses tanpa izin."
        );

        JPanel entryForm = new JPanel(new GridLayout(3, 2, 10, 8));
        entryForm.setOpaque(false);

        JComboBox<String> catBox = new JComboBox<>(new String[]{
            "Gaslighting / Kekerasan Verbal",
            "Kontrol Finansial",
            "Isolasi Sosial / Cemburu Berlebihan",
            "Pelanggaran Batasan Pribadi"
        });
        catBox.setFont(FONT_BODY);

        JTextField descField = new JTextField();
        styleField(descField);

        JSpinner sevSpinner = new JSpinner(new SpinnerNumberModel(7, 1, 10, 1));
        sevSpinner.setFont(FONT_BODY);

        JLabel l1 = new JLabel("Kategori Insiden:"); l1.setFont(FONT_BOLD);
        JLabel l2 = new JLabel("Deskripsi Faktual Kejadian:"); l2.setFont(FONT_BOLD);
        JLabel l3 = new JLabel("Tingkat Keparahan (1–10):"); l3.setFont(FONT_BOLD);

        entryForm.add(l1); entryForm.add(catBox);
        entryForm.add(l2); entryForm.add(descField);
        entryForm.add(l3); entryForm.add(sevSpinner);

        JTextArea logArea = createStyledOutput(10);
        logArea.setText("Klik 'Dekripsi & Lihat Riwayat' untuk membuka catatan tersimpan dengan PIN aktif.");

        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnBar.setOpaque(false);
        JButton addLogBtn = styleButton("Enkripsi & Simpan", ACCENT_ROSE);
        JButton refreshBtn = styleButton("Dekripsi & Lihat Riwayat", ACCENT_BLUE);
        JButton exportBtn = styleButton("Ekspor Laporan (.txt)", ACCENT_TEAL);

        addLogBtn.addActionListener(e -> {
            try {
                if (descField.getText().isBlank()) return;
                controller.logIncident(currentUser, (String) catBox.getSelectedItem(), descField.getText().trim(), (int) sevSpinner.getValue());
                descField.setText("");
                refreshBtn.doClick();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage());
            }
        });

        refreshBtn.addActionListener(e -> {
            try {
                List<IncidentEntry> entries = controller.getIncidentHistory(currentUser);
                StringBuilder sb = new StringBuilder("=== RIWAYAT INSIDEN TERDEKRIPSI (" + currentUser.getName() + ") ===\n");
                for (IncidentEntry entry : entries) {
                    sb.append(entry.formatAsReport()).append("\n");
                }
                logArea.setText(sb.toString());
            } catch (Exception ex) {
                logArea.setText("Gagal membuka brankas terenkripsi: " + ex.getMessage());
            }
        });

        exportBtn.addActionListener(e -> {
            String path = "Laporan_VowGuard_" + currentUser.getUserId() + ".txt";
            boolean ok = controller.exportSummaryReport(currentUser, latestResult, path);
            JOptionPane.showMessageDialog(this, ok ? "Laporan berhasil diekspor ke: " + path : "Gagal mengekspor laporan.");
        });

        btnBar.add(addLogBtn);
        btnBar.add(refreshBtn);
        btnBar.add(exportBtn);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(entryForm, BorderLayout.CENTER);
        top.add(btnBar, BorderLayout.SOUTH);

        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setOpaque(false);
        body.add(top, BorderLayout.NORTH);
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(new LineBorder(CARD_BORDER, 1, true));
        body.add(logScroll, BorderLayout.CENTER);

        card.add(body, BorderLayout.CENTER);
        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }
}