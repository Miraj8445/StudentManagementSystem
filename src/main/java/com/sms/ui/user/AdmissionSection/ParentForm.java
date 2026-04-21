package com.sms.ui.user.AdmissionSection;

import javax.swing.*;
import java.awt.*;

public class ParentForm extends JFrame {

    JTextField fatherName, fatherAadhar, motherName, motherAadhar;

    public ParentForm() {

        setTitle("Parent Details");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));

        JButton backBtn = new JButton("← Back");
        backBtn.setBackground(new Color(200, 60, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        backBtn.setOpaque(true);

        backBtn.addActionListener(e -> {
            new StudentForm(com.sms.utils.StudentData.studentClass); // 🔥 wapas step 1
            dispose();
        });

        JLabel title = new JLabel("Parent Details", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Form
        JPanel form = new JPanel(new GridLayout(8, 1, 8, 8));
        form.setBackground(new Color(20, 20, 40));
        form.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        fatherName = new JTextField();
        fatherAadhar = new JTextField();
        motherName = new JTextField();
        motherAadhar = new JTextField();

        style(fatherName);
        style(fatherAadhar);
        style(motherName);
        style(motherAadhar);

        form.add(label("Father Name"));
        form.add(fatherName);

        form.add(label("Father Aadhar (Optional)"));
        form.add(fatherAadhar);

        form.add(label("Mother Name"));
        form.add(motherName);

        form.add(label("Mother Aadhar (Optional)"));
        form.add(motherAadhar);

        // 🔹 Next Button
        JButton nextBtn = new JButton("Next");
        nextBtn.setBackground(new Color(0, 150, 100));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        nextBtn.setOpaque(true);

        nextBtn.addActionListener(e -> {

            if (validateForm()) {

                // 🔥 save parent data (TEMP)
                com.sms.utils.StudentData.fatherName = fatherName.getText();
                com.sms.utils.StudentData.fatherAadhar = fatherAadhar.getText();
                com.sms.utils.StudentData.motherName = motherName.getText();
                com.sms.utils.StudentData.motherAadhar = motherAadhar.getText();

                // 👉 next screen open
                new CommunicationForm();
                dispose();
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(20, 20, 40));
        btnPanel.add(nextBtn);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private JLabel label(String t) {
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);
        return l;
    }

    private void style(JTextField f) {
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
    }

    private boolean validateForm() {

        if (fatherName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Father Name required ❌");
            return false;
        }

        if (motherName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mother Name required ❌");
            return false;
        }

        return true;
    }
}
