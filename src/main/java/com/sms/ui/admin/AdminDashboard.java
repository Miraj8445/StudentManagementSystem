package com.sms.ui.admin;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top
        JLabel title = new JLabel("ADMIN PANEL", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(title, BorderLayout.NORTH);

        // 🔹 Center Grid
        JPanel grid = new JPanel(new GridLayout(4, 4, 15, 15));
        grid.setBackground(new Color(20, 20, 40));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🔥 Buttons
        JButton prospectsBtn = createButton("Prospects");
        JButton studentBtn = createButton("Students");
        JButton feesBtn = createButton("Fees");
        JButton resultBtn = createButton("Result");

        JButton teacherBtn = createButton("Teacher Panel");
        JButton icardBtn = createButton("I Card");
        JButton admitBtn = createButton("Admit Card");
        JButton bonafideBtn = createButton("Bonafide");

        JButton nodueBtn = createButton("No Due");
        JButton tcBtn = createButton("Transfer Certificate");
        JButton donationBtn = createButton("Donation");
        JButton noticeBtn = createButton("Notice");

        JButton paymentBtn = createButton("Payment History");
        JButton logoutBtn = createButton("Logout");

        // 🔹 Actions (abhi basic)
//        prospectsBtn.addActionListener(e -> new com.sms.ui.admin.ProspectsScreen());

        logoutBtn.addActionListener(e -> {
            new com.sms.ui.common.LoginScreen();
            dispose();
        });

        // 🔹 Add
        grid.add(prospectsBtn);
        grid.add(studentBtn);
        grid.add(feesBtn);
        grid.add(resultBtn);

        grid.add(teacherBtn);
        grid.add(icardBtn);
        grid.add(admitBtn);
        grid.add(bonafideBtn);

        grid.add(nodueBtn);
        grid.add(tcBtn);
        grid.add(donationBtn);
        grid.add(noticeBtn);

        grid.add(paymentBtn);
        grid.add(logoutBtn);

        panel.add(grid, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);

        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setOpaque(true);

        return btn;
    }
}