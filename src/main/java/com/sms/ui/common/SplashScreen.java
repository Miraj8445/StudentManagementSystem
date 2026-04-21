package com.sms.ui.common;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    private JProgressBar progressBar;
    private JLabel percentLabel;

    public SplashScreen() {
        setSize(650, 400);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(15, 15, 35));

        // 🔹 Top Right → App Name
        JLabel appName = new JLabel("Student Management System");
        appName.setForeground(Color.WHITE);
        appName.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.setOpaque(false);
        topPanel.add(appName);

        // 🔹 Center → School Name
        JLabel schoolLabel = new JLabel("Ideal Public School / Dankuni Mission", JLabel.CENTER);
        schoolLabel.setForeground(Color.WHITE);
        schoolLabel.setFont(new Font("Arial", Font.BOLD, 26));

        // 🔹 Bottom Section
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        JPanel progressPanel = new JPanel(new GridLayout(2, 1));
        progressPanel.setOpaque(false);

        percentLabel = new JLabel("0%", JLabel.CENTER);
        percentLabel.setForeground(Color.GREEN);
        percentLabel.setFont(new Font("Arial", Font.BOLD, 16));

        progressBar = new JProgressBar();
        progressBar.setForeground(Color.GREEN);
        progressBar.setBackground(Color.DARK_GRAY);

        progressPanel.add(percentLabel);
        progressPanel.add(progressBar);

        // 🔹 Developer Info (Right Bottom)
        JLabel devInfo = new JLabel(
                "<html><div style='text-align:right;'>"
                        + "Developed by Miraj Ali<br>"
                        + "Email: alimiraj191@gmail.com<br>"
                        + "Phone: 8445482180"
                        + "</div></html>"
        );
        devInfo.setForeground(Color.LIGHT_GRAY);
        devInfo.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel devPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        devPanel.setOpaque(false);
        devPanel.add(devInfo);

        bottomPanel.add(progressPanel, BorderLayout.CENTER);
        bottomPanel.add(devPanel, BorderLayout.SOUTH);

        // 🔹 Add All
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(schoolLabel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);

        load();
    }

    private void load() {
        new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    int value = i;

                    SwingUtilities.invokeLater(() -> {
                        progressBar.setValue(value);
                        percentLabel.setText(value + "%");
                    });

                    Thread.sleep(20);
                }

                dispose();

                SwingUtilities.invokeLater(() -> {
                    new LoginScreen();
                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}