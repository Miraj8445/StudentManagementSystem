package com.sms.ui.user.AdmissionSection;

import com.sms.utils.StudentData;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DocumentsUploadForm extends JFrame {

    JLabel photoLabel, birthLabel, aadharLabel, tcLabel;

    public DocumentsUploadForm() {

        setTitle("Upload Documents");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));

        JButton backBtn = new JButton("← Back");
        styleButton(backBtn, new Color(200, 60, 60));

        backBtn.addActionListener(e -> {
            new AdditionalDetailsForm();
            dispose();
        });

        JLabel title = new JLabel("Documents Upload", JLabel.CENTER);
        title.setForeground(Color.YELLOW);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 GRID
        JPanel form = new JPanel(new GridLayout(1, 4, 20, 20));
        form.setPreferredSize(new Dimension(600, 220));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        form.setBackground(new Color(20, 20, 40));

        photoLabel = label("No File");
        birthLabel = label("No File");
        aadharLabel = label("No File");
        tcLabel = label("No File");

        form.add(uploadCard("PHOTO Upload", photoLabel, "photo"));
        form.add(uploadCard("B/C Upload", birthLabel, "birth"));
        form.add(uploadCard("Aadhar Upload", aadharLabel, "aadhar"));
        form.add(uploadCard("T/C Upload", tcLabel, "tc"));

        restoreFiles();

        // 🔹 Preview Button
        JButton nextBtn = new JButton("Preview");
        styleButton(nextBtn, new Color(0, 150, 100));

        nextBtn.addActionListener(e -> {
            new PreviewScreen();
            dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(20, 20, 40));
        btnPanel.add(nextBtn);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    // 🔥 COMMON BUTTON STYLE (FIXED)
    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));

        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(true);

        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI()); // 🔥 FIX
    }

    // 🔥 Upload Card
    private JPanel uploadCard(String title, JLabel label, String type) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        card.setPreferredSize(new Dimension(150, 180));

        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        JButton btn = new JButton(title);
        styleButton(btn, new Color(0, 150, 100)); // 🔥 reuse

        btn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int res = chooser.showOpenDialog(null);

            if (res == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                setImagePreview(label, file.getAbsolutePath());

                switch (type) {
                    case "photo" -> StudentData.photoPath = file.getAbsolutePath();
                    case "birth" -> StudentData.birthCertPath = file.getAbsolutePath();
                    case "aadhar" -> StudentData.aadharPath = file.getAbsolutePath();
                    case "tc" -> StudentData.tcPath = file.getAbsolutePath();
                }
            }
        });

        card.add(label, BorderLayout.CENTER);
        card.add(btn, BorderLayout.SOUTH);

        return card;
    }

    // 🔥 Image Preview
    private void setImagePreview(JLabel label, String path) {
        try {
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(img));
            label.setText("");
        } catch (Exception e) {
            label.setText("Invalid File");
        }
    }

    // 🔥 Restore
    private void restoreFiles() {

        if (StudentData.photoPath != null)
            setImagePreview(photoLabel, StudentData.photoPath);

        if (StudentData.birthCertPath != null)
            setImagePreview(birthLabel, StudentData.birthCertPath);

        if (StudentData.aadharPath != null)
            setImagePreview(aadharLabel, StudentData.aadharPath);

        if (StudentData.tcPath != null)
            setImagePreview(tcLabel, StudentData.tcPath);
    }

    private JLabel label(String t) {
        JLabel l = new JLabel(t, JLabel.CENTER);
        l.setForeground(Color.BLACK);
        return l;
    }
}