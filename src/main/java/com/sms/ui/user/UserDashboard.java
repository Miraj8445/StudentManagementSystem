package com.sms.ui.user;

import javax.swing.*;
import java.awt.*;
import com.sms.utils.Session;

public class UserDashboard extends JFrame {

    public UserDashboard() {
        setTitle("User Dashboard");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 🔹 Background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(20, 20, 40));

        // 🔹 Card Panel
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(350, 220));
        panel.setBackground(new Color(35, 35, 70));
        panel.setLayout(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🔹 Title
        JLabel title = new JLabel("Select School", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // 🔹 Buttons
        JButton idealBtn = createButton("Ideal Public School");
        JButton dankuniBtn = createButton("Dankuni Mission");

        // 🔹 Add
        panel.add(title);
        panel.add(idealBtn);
        panel.add(dankuniBtn);

        background.add(panel);
        add(background);

        // 🔹 Actions
        idealBtn.addActionListener(e -> {
            Session.schoolName = "Ideal Public School";
            new MainDashboard(); // next screen
            dispose();
        });

        dankuniBtn.addActionListener(e -> {
            Session.schoolName = "Dankuni Mission";
            new MainDashboard();
            dispose();
        });

        setVisible(true);
    }

    // 🔹 Button Style (Reusable)
    private JButton createButton(String text) {
        JButton btn = new JButton(text);

        btn.setPreferredSize(new Dimension(200, 40));
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 255), 2, true));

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