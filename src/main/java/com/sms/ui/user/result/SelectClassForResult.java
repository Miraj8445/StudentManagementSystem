package com.sms.ui.user.result;

import com.sms.utils.Session;

import javax.swing.*;
import java.awt.*;

public class SelectClassForResult extends JFrame {

    public SelectClassForResult() {

        setTitle("Select Class");
        setSize(500, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top → School Name
        JLabel schoolLabel = new JLabel(Session.schoolName, JLabel.CENTER);
        schoolLabel.setForeground(Color.WHITE);
        schoolLabel.setFont(new Font("Arial", Font.BOLD, 20));
        schoolLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // 🔹 Class Panel
        JPanel classPanel = new JPanel(new GridLayout(4, 3, 10, 10));
        classPanel.setBackground(new Color(20, 20, 40));
        classPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] classes = {
                "Nursery","KG","1","2","3","4",
                "5","6","7","8","9","10"
        };

        for (String cls : classes) {

            JButton btn = new JButton("Class " + cls);

            // 🔥 FIX BUTTON UI
            btn.setBackground(new Color(0,120,255));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // 🔥 IMPORTANT FIX (text white issue solve)
            btn.setContentAreaFilled(false);
            btn.setOpaque(true);
            btn.setBorderPainted(false);

            btn.addActionListener(e -> {
                new ResultForm(cls); // class pass
                dispose();
            });

            classPanel.add(btn);
        }

        panel.add(schoolLabel, BorderLayout.NORTH);
        panel.add(classPanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}