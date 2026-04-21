package com.sms.ui.user.AdmissionSection;

import com.sms.ui.user.MainDashboard;

import javax.swing.*;
import java.awt.*;

public class AdmissionDashboard extends JFrame {

    public AdmissionDashboard() {
        setTitle("New Admission");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top Panel (Back + Title)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));

        // 🔙 Back Button
        JButton backBtn = new JButton("← Back");

        backBtn.setBackground(new Color(200, 60, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setFont(new Font("Arial", Font.BOLD, 12));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1, true));

        // 🔙 Action
        backBtn.addActionListener(e -> {
            new MainDashboard();
            dispose();
        });

        // 🔹 Title
        JLabel title = new JLabel("New Student Registration", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        // Add to top panel
        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Class Buttons Panel
        JPanel classPanel = new JPanel(new GridLayout(4, 3, 15, 15));
        classPanel.setBackground(new Color(20, 20, 40));
        classPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        String[] classes = {
                "Nursery", "KG", "1", "2", "3", "4",
                "5", "6", "7", "8", "9", "10"
        };

        for (String cls : classes) {
            JButton btn = createButton("Class " + cls);

            btn.addActionListener(e -> {
                new StudentForm(cls); // 👈 class pass kar
                dispose();
            });

            classPanel.add(btn);
        }

        panel.add(topPanel, BorderLayout.NORTH); // ✅ FIXED
        panel.add(classPanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    // 🔹 Button Style
    private JButton createButton(String text) {
        JButton btn = new JButton(text);

        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 255), 2, true));

        // Hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 150, 255));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 120, 255));
            }
        });

        return btn;
    }
}