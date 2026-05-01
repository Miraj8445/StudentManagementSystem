package com.sms.ui.user;

import com.sms.ui.user.prospectus.ProspectsScreen;
import com.sms.ui.common.SchoolSelectionScreen;
import com.sms.ui.user.AdmissionSection.AdmissionOptionsScreen;
import com.sms.ui.user.result.ResultForm;
import com.sms.ui.user.result.SelectClassForResult;
import com.sms.utils.Session;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    private JButton createButton(String text) {

        JButton btn = new JButton(text);

        btn.setPreferredSize(new Dimension(180, 40));
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setOpaque(true);

        return btn;
    }

    public MainDashboard() {
        setTitle("Dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top Panel (Back + School Name)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));

        // 🔙 Back Button
        JButton backBtn = new JButton("← Back");

        backBtn.setBackground(new Color(200, 60, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Arial", Font.BOLD, 12));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1, true));

        // 🔥 Fix rendering
        backBtn.setContentAreaFilled(false);
        backBtn.setOpaque(true);

        // 🔙 Action
        backBtn.addActionListener(e -> {
            new SchoolSelectionScreen(); // 👈 wapas school select
            dispose();
        });

        // 🔹 School Name Center
        JLabel schoolLabel = new JLabel(Session.schoolName, JLabel.CENTER);
        schoolLabel.setForeground(Color.WHITE);
        schoolLabel.setFont(new Font("Arial", Font.BOLD, 20));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(schoolLabel, BorderLayout.CENTER);

        // 🔹 Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(20, 20, 40));
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

// 🔹 New Admission Button
        JButton admissionBtn = createButton("New Admission");
        admissionBtn.addActionListener(e -> {
            new AdmissionOptionsScreen();
            dispose();
        });

// 🔹 Other Buttons
        JButton prospectsBtn = createButton("Prospects");
        prospectsBtn.addActionListener(e -> {
            new ProspectsScreen();  // 🔥 open screen
            dispose();              // current dashboard band
        });

        JButton readmissionBtn = createButton("Re-Admission");
        JButton quotationBtn = createButton("Quotation");

        JButton teacherBtn = createButton("Teacher Panel");
        JButton icardBtn = createButton("I Card");
        JButton admitBtn = createButton("Admit Card");

        JButton bonafideBtn = createButton("Bonafide");
        JButton nodueBtn = createButton("No Due");
        JButton tcBtn = createButton("Transfer Certificate");

        JButton feesBtn = createButton("Fees Payment");

        JButton resultBtn = createButton("Result Generate");

        resultBtn.addActionListener(e -> {
            new SelectClassForResult(); // ✅ yaha ye aayega
        });
        JButton studentBtn = createButton("Student");
        studentBtn.addActionListener(e -> {
            new StudentListScreen();
            dispose();
        });

        JButton paymentBtn = createButton("Payment History");
        JButton donationBtn = createButton("Donation");
        JButton noticeBtn = createButton("Notice");

// 🔹 Add all buttons
        centerPanel.add(admissionBtn);
        centerPanel.add(prospectsBtn);
        centerPanel.add(readmissionBtn);
        centerPanel.add(quotationBtn);

        centerPanel.add(teacherBtn);
        centerPanel.add(icardBtn);
        centerPanel.add(admitBtn);

        centerPanel.add(bonafideBtn);
        centerPanel.add(nodueBtn);
        centerPanel.add(tcBtn);

        centerPanel.add(feesBtn);
        centerPanel.add(resultBtn);
        centerPanel.add(studentBtn);

        centerPanel.add(paymentBtn);
        centerPanel.add(donationBtn);
        centerPanel.add(noticeBtn);

//        centerPanel.add(addStudentBtn);

        panel.add(topPanel, BorderLayout.NORTH); // ✅ replace
        panel.add(centerPanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}