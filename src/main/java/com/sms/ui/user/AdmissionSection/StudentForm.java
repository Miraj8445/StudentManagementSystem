package com.sms.ui.user.AdmissionSection;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;

public class StudentForm extends JFrame {

    JTextField nameField, aadharField, contactField, whatsappField;
    JComboBox<String> genderBox;
    JDateChooser dobChooser;

    public StudentForm(String selectedClass) {

        setTitle("Student Registration");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 40));

        // 🔹 Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 40));

        JButton backBtn = new JButton("← Back");

        backBtn.setBackground(new Color(200, 60, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setFocusPainted(false);

// 🔥 FORCE RENDER FIX
        backBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        backBtn.setOpaque(true);
        backBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        backBtn.addActionListener(e -> {
            new AdmissionDashboard();
            dispose();
        });

        JLabel title = new JLabel("Details Of Student (" + selectedClass + ")", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Form Panel
        JPanel formPanel = new JPanel(new GridLayout(12, 1, 8, 8));
        formPanel.setBackground(new Color(20, 20, 40));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        nameField = new JTextField();
        aadharField = new JTextField();
        contactField = new JTextField();
        whatsappField = new JTextField();

        // 🔥 Calendar DOB
        dobChooser = new JDateChooser();
        dobChooser.setDateFormatString("dd-MM-yyyy");

        String[] genders = {"Male", "Female", "Other"};
        genderBox = new JComboBox<>(genders);

        styleField(nameField);
        styleField(aadharField);
        styleField(contactField);
        styleField(whatsappField);

        // 🔥 Contact → number only
        contactField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) {
                    e.consume();
                }
            }
        });

        // 🔹 Add Fields
        formPanel.add(label("Name of the Student"));
        formPanel.add(nameField);

        formPanel.add(label("Date of Birth"));
        formPanel.add(dobChooser);

        formPanel.add(label("Gender"));
        formPanel.add(genderBox);

        formPanel.add(label("Student Aadhar No. (Optional)"));
        formPanel.add(aadharField);

        formPanel.add(label("Contact Number"));
        formPanel.add(contactField);

        formPanel.add(label("WhatsApp Number (Optional)"));
        formPanel.add(whatsappField);

        // 🔹 Next Button
        JButton nextBtn = new JButton("Next");

        nextBtn.setBackground(new Color(0, 150, 100));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFont(new Font("Arial", Font.BOLD, 14));
        nextBtn.setFocusPainted(false);

// 🔥 FORCE RENDER FIX
        nextBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        nextBtn.setOpaque(true);
        nextBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));

        nextBtn.addActionListener(e -> {
            if (validateForm()) {

                // 🔥 Save temporarily
                com.sms.utils.StudentData.name = nameField.getText();
                com.sms.utils.StudentData.dob = dobChooser.getDate();
                com.sms.utils.StudentData.gender = genderBox.getSelectedItem().toString();
                com.sms.utils.StudentData.aadhar = aadharField.getText();
                com.sms.utils.StudentData.contact = contactField.getText();
                com.sms.utils.StudentData.whatsapp = whatsappField.getText();
                com.sms.utils.StudentData.studentClass = selectedClass;

                // 👉 Next Screen
                new ParentForm();
                dispose();
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(20, 20, 40));
        btnPanel.add(nextBtn);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    // 🔹 Label
    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    // 🔹 Input Style
    private void styleField(JTextField field) {
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
        field.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    // 🔥 Validation
    private boolean validateForm() {

        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required ❌");
            return false;
        }

        if (dobChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Select Date of Birth ❌");
            return false;
        }

        if (genderBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select Gender ❌");
            return false;
        }

        if (contactField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Contact Number is required ❌");
            return false;
        }

        return true;
    }
}