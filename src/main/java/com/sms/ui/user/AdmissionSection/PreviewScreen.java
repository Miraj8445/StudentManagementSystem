package com.sms.ui.user.AdmissionSection;

import com.sms.utils.StudentData;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PreviewScreen extends JFrame {

    public PreviewScreen() {

        setTitle("Preview");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(20, 20, 40));

        // 🔹 Title
        JLabel title = new JLabel("Student Preview", JLabel.CENTER);
        title.setForeground(Color.YELLOW);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // 🔹 Content Panel
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        content.add(section("Student Details",
                "Name: " + StudentData.name,
                "Father: " + StudentData.fatherName,
                "Class: " + StudentData.presentClass,
                "Gender: " + StudentData.gender
        ));

        content.add(section("Contact",
                "Phone: " + StudentData.contact,
                "WhatsApp: " + StudentData.whatsapp
        ));

        content.add(section("Address",
                "Village: " + StudentData.village,
                "Post: " + StudentData.post,
                "State: " + StudentData.state
        ));

        content.add(section("Academic",
                "Previous Class: " + StudentData.previousClass,
                "Present Class: " + StudentData.presentClass,
                "Medium: " + StudentData.medium
        ));

        content.add(section("Additional",
                "Bank: " + StudentData.bankName,
                "BPL: " + StudentData.bpl
        ));

        content.add(section("Documents",
                "Photo: " + getFileName(StudentData.photoPath),
                "Birth Cert: " + getFileName(StudentData.birthCertPath),
                "Aadhar: " + getFileName(StudentData.aadharPath),
                "TC: " + getFileName(StudentData.tcPath)
        ));

        JScrollPane scroll = new JScrollPane(content);

        // 🔹 Buttons
        JButton backBtn = new JButton("← Back");
        JButton submitBtn = new JButton("Final Submit");

        styleBtn(backBtn, new Color(200, 60, 60));
        styleBtn(submitBtn, new Color(0, 150, 100));

        backBtn.addActionListener(e -> {
            new DocumentsUploadForm();
            dispose();
        });

        submitBtn.addActionListener(e -> {

            // 🔥 ID Generate
            String studentId = com.sms.utils.StudentIdGenerator.generateId();

            // 🔥 Save DB
            saveStudent(studentId);

            // 🔥 Next Screen
            new SuccessScreen(studentId);

            dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(20, 20, 40));
        btnPanel.add(backBtn);
        btnPanel.add(submitBtn);

        main.add(title, BorderLayout.NORTH);
        main.add(scroll, BorderLayout.CENTER);
        main.add(btnPanel, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    // 🔥 Section UI
    private JPanel section(String title, String... data) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.setBackground(Color.WHITE);

        for (String d : data) {
            JLabel lbl = new JLabel(d);
            lbl.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            panel.add(lbl);
        }

        return panel;
    }

    // 🔥 Button Style
    private void styleBtn(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
    }

    // 🔥 File Name Helper
    private String getFileName(String path) {
        if (path == null) return "Not Uploaded";
        return new File(path).getName();
    }
    private void saveStudent(String studentId) {

        try {
            java.sql.Connection con = com.sms.db.DBConnection.connect();

            java.sql.PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students(student_id, name) VALUES (?, ?)"
            );

            ps.setString(1, studentId);
            ps.setString(2, com.sms.utils.StudentData.name);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}