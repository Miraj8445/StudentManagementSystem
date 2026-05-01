package com.sms.ui.common;

import com.sms.ui.user.UserDashboard;
import com.sms.utils.Session; // 🔥 IMPORTANT

import javax.swing.*;
import java.awt.*;

public class LoginScreen extends JFrame {

    JTextField username;
    JPasswordField password;

    public LoginScreen() {
        setTitle("Login");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(20, 20, 40));

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(320, 260));
        panel.setBackground(new Color(35, 35, 70));
        panel.setLayout(new GridLayout(6, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Login", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel userLabel = new JLabel("User ID");
        userLabel.setForeground(Color.LIGHT_GRAY);

        username = new JTextField();
        styleField(username);

        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(Color.LIGHT_GRAY);

        password = new JPasswordField();
        styleField(password);

        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(120, 35));
        loginBtn.setBackground(new Color(0, 120, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 255), 2, true));

        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(0, 150, 255));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(0, 120, 255));
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(loginBtn);

        panel.add(title);
        panel.add(userLabel);
        panel.add(username);
        panel.add(passLabel);
        panel.add(password);
        panel.add(btnPanel);

        background.add(panel);
        add(background);

        loginBtn.addActionListener(e -> login());

        setVisible(true);
    }

    private void styleField(JTextField field) {
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
        field.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
    }

    // 🔐 UPDATED LOGIN LOGIC
//    private void login() {
//
//        String user = username.getText();
//        String pass = new String(password.getPassword());
//
//        // 👑 Admin
//        // 👑 Admin
//        if (user.equals("admin") && pass.equals("1234")) {
//
//            com.sms.utils.Session.role = "admin"; // 🔥 yaha
//
//            JOptionPane.showMessageDialog(this, "Admin Login Success ✅");
//            dispose();
//            new com.sms.ui.admin.AdminDashboard(); // 🔥 yaha change
//        }
//
//        // 👤 User
//        else if (user.equals("user") && pass.equals("1234")) {
//
//            Session.role = "user"; // 🔥 ADD
//
//            JOptionPane.showMessageDialog(this, "User Login Success ✅");
//            dispose();
//            new UserDashboard();
//        }
//
//        // ❌ Invalid
//        else {
//            JOptionPane.showMessageDialog(this, "Invalid Login ❌");
//        }
//    }

    private void login() {
        String user = username.getText();
        String pass = new String(password.getPassword());

        // 👑 Admin
        if (user.equals("admin") && pass.equals("1234")) {
            com.sms.utils.Session.role = "admin";
            JOptionPane.showMessageDialog(this, "Admin Login Success ✅");
            dispose();
            new com.sms.ui.admin.AdminDashboard();
        }
        // 👤 User
        else if (user.equals("user") && pass.equals("1234")) {
            Session.role = "user";
            JOptionPane.showMessageDialog(this, "User Login Success ✅");
            dispose();
            new UserDashboard(); // Ya fir SchoolSelectionScreen() if UserDashboard is skipped
        }
        // ❌ Invalid
        else {
            JOptionPane.showMessageDialog(this, "Invalid Login ❌");
        }
    }
}