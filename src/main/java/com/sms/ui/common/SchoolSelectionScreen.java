package com.sms.ui.common;

import javax.swing.*;
import java.awt.*;

import com.sms.ui.user.MainDashboard;
import com.sms.utils.Session;

public class SchoolSelectionScreen extends JFrame {

    public SchoolSelectionScreen() {
        setTitle("Select School");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🔹 Background
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Card Panel
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(350, 220));
        card.setBackground(new Color(35, 35, 70));
        card.setLayout(new GridLayout(3, 1, 15, 15));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🔹 Title
        JLabel title = new JLabel("Select School", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // 🔹 Buttons
        JButton idealBtn = createButton("Ideal Public School");
        JButton dankuniBtn = createButton("Dankuni Mission");

        // 🔹 Add
        card.add(title);
        card.add(idealBtn);
        card.add(dankuniBtn);

        panel.add(card);
        add(panel);

        // 🔹 Actions
        idealBtn.addActionListener(e -> {
            Session.schoolName = "Ideal Public School"; // 🔥 important
            new MainDashboard(); // next screen
            dispose(); // current band
        });

        dankuniBtn.addActionListener(e -> {
            Session.schoolName = "Dankuni Mission"; // 🔥 important
            new MainDashboard();
            dispose();
        });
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
        btn.setPreferredSize(new Dimension(200, 40));

        // Hover effect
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