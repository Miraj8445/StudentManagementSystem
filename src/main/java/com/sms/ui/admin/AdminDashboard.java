package com.sms.ui.admin;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContentPanel;

    public AdminDashboard() {

        setTitle("ERP Admin Panel - Student Management System");
        setSize(1000, 600); // Larger size for ERP feel
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Main Layout: BorderLayout for Sidebar and Content
        JPanel backgroundPanel = new JPanel(new BorderLayout());
        
        // 🔹 1. SIDEBAR (Left Panel)
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBackground(new Color(30, 30, 45)); // Dark theme sidebar
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        
        // Sidebar Title
        JLabel brandLabel = new JLabel("ERP Admin");
        brandLabel.setFont(new Font("Arial", Font.BOLD, 22));
        brandLabel.setForeground(Color.WHITE);
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        brandLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));
        sidebar.add(brandLabel);

        // Sidebar Buttons
        JButton dashboardBtn = createSidebarButton("Dashboard");
        JButton ipsStudentsBtn = createSidebarButton("Ideal Public School");
        JButton dmStudentsBtn = createSidebarButton("Dankuni Mission");
        JButton feesBtn = createSidebarButton("Fees & Finance");
        JButton teachersBtn = createSidebarButton("Teacher Panel");
        JButton logoutBtn = createSidebarButton("Logout");

        sidebar.add(dashboardBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(ipsStudentsBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(dmStudentsBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(feesBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(teachersBtn);
        
        sidebar.add(Box.createVerticalGlue()); // Push logout to bottom
        sidebar.add(logoutBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // 🔹 2. MAIN CONTENT AREA (Center Panel using CardLayout)
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        
        // 2a. Dashboard Home Panel (Old Grid converted to a panel)
        JPanel homePanel = createHomePanel();
        mainContentPanel.add(homePanel, "Dashboard");

        // 2b. Class-Wise Student Panel for IPS
        ClassWiseStudentPanel ipsStudentPanel = new ClassWiseStudentPanel("Ideal Public School", true);
        mainContentPanel.add(ipsStudentPanel, "IPS_Students");

        // 2c. Class-Wise Student Panel for DM
        ClassWiseStudentPanel dmStudentPanel = new ClassWiseStudentPanel("Dankuni Mission", true);
        mainContentPanel.add(dmStudentPanel, "DM_Students");

        // 🔹 Button Actions
        dashboardBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "Dashboard"));
        ipsStudentsBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "IPS_Students"));
        dmStudentsBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "DM_Students"));

        logoutBtn.addActionListener(e -> {
            new com.sms.ui.common.LoginScreen();
            dispose();
        });

        // Add to background
        backgroundPanel.add(sidebar, BorderLayout.WEST);
        backgroundPanel.add(mainContentPanel, BorderLayout.CENTER);

        add(backgroundPanel);
        setVisible(true);
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(new Color(30, 30, 45)); // match sidebar
        btn.setForeground(new Color(200, 200, 220));
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(50, 50, 70));
                btn.setForeground(Color.WHITE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(30, 30, 45));
                btn.setForeground(new Color(200, 200, 220));
            }
        });

        return btn;
    }

    // Creates the default grid view for the Home Dashboard
    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Welcome to Admin Dashboard", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(50, 50, 50));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 4, 15, 15));
        grid.setBackground(new Color(245, 245, 245));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add placeholder modules for the home dashboard
        grid.add(createDashboardCard("Prospects", new Color(41, 128, 185)));
        grid.add(createDashboardCard("Fees Overview", new Color(39, 174, 96)));
        grid.add(createDashboardCard("Results", new Color(142, 68, 173)));
        grid.add(createDashboardCard("Notices", new Color(211, 84, 0)));
        grid.add(createDashboardCard("Admit Cards", new Color(44, 62, 80)));
        grid.add(createDashboardCard("Donations", new Color(243, 156, 18)));

        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createDashboardCard(String title, Color bgColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bgColor);
        card.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel label = new JLabel(title, JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        
        card.add(label, BorderLayout.CENTER);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return card;
    }
}