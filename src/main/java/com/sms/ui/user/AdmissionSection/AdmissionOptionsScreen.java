package com.sms.ui.user.AdmissionSection;

import com.sms.ui.user.MainDashboard;

import javax.swing.*;
import java.awt.*;

public class AdmissionOptionsScreen extends JFrame {

    public AdmissionOptionsScreen() {
        setTitle("Admission Options");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top Panel (Back + Title)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));

        JButton backBtn = new JButton("← Back");
        backBtn.setForeground(Color.WHITE);
        backBtn.setBackground(new Color(200, 60, 60));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1, true));

        backBtn.addActionListener(e -> {
            new MainDashboard();
            dispose();
        });

        JLabel title = new JLabel("Admission Panel", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Center Panel (3 Buttons)
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        centerPanel.setBackground(new Color(20, 20, 40));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        JButton regBtn = createButton("New Student Registration");
        JButton receiptBtn = createButton("Admission Receipt");
        JButton deliveryBtn = createButton("Item Delivery Receipt");

        // 🔹 Actions
        regBtn.addActionListener(e -> {
            new AdmissionDashboard(); // 👈 Nursery to 10 wala screen
            dispose();
        });

        receiptBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Admission Receipt Module");
        });

        deliveryBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Item Delivery Receipt Module");
        });

        centerPanel.add(regBtn);
        centerPanel.add(receiptBtn);
        centerPanel.add(deliveryBtn);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    // 🔹 Button Style
    private JButton createButton(String text) {
        JButton btn = new JButton(text);

        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 40));

        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 255), 2, true));

        return btn;
    }
}