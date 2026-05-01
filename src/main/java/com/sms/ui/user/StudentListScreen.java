package com.sms.ui.user;

import com.sms.ui.admin.ClassWiseStudentPanel;

import javax.swing.*;
import java.awt.*;

public class StudentListScreen extends JFrame {

    public StudentListScreen() {
        setTitle("Student List");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(20, 20, 40));

        // 🔹 TOP PANEL (Back Button + Title)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton backBtn = new JButton("← Back to Dashboard");
        backBtn.setBackground(new Color(200, 60, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Arial", Font.BOLD, 12));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        backBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());

        backBtn.addActionListener(e -> {
            new MainDashboard();
            dispose();
        });

        JLabel titleLabel = new JLabel("School Students Data", JLabel.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);

        // 🔹 CENTER PANEL (Reuse the ClassWiseStudentPanel)
        ClassWiseStudentPanel studentDataPanel = new ClassWiseStudentPanel(null, false);

        // Add to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(studentDataPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }
}
