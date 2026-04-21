package com.sms.ui.user.AdmissionSection;

import com.sms.utils.StudentData;

import javax.swing.*;
import java.awt.*;

public class AdditionalDetailsForm extends JFrame {

    JTextField bankField, branchField, accountField, ifscField;
    JComboBox<String> bplBox, disadvantageBox, homelessBox;

    public AdditionalDetailsForm() {

        setTitle("Additional Details");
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
        backBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        backBtn.setOpaque(true);

        backBtn.addActionListener(e -> {
            new AcademicForm(); // 👈 previous screen
            dispose();
        });

        JLabel title = new JLabel("Additional Details", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Form Panel
        JPanel form = new JPanel(new GridLayout(14, 1, 8, 8));
        form.setBackground(new Color(20, 20, 40));
        form.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        bankField = new JTextField();
        branchField = new JTextField();
        accountField = new JTextField();
        ifscField = new JTextField();

        style(bankField);
        style(branchField);
        style(accountField);
        style(ifscField);

        String[] yesNo = {"Yes", "No"};

        bplBox = new JComboBox<>(yesNo);
        disadvantageBox = new JComboBox<>(yesNo);
        homelessBox = new JComboBox<>(yesNo);

        styleBox(bplBox);
        styleBox(disadvantageBox);
        styleBox(homelessBox);

        // 🔹 Add Fields
        form.add(label("Bank Name"));
        form.add(bankField);

        form.add(label("Branch Name"));
        form.add(branchField);

        form.add(label("Account Number"));
        form.add(accountField);

        form.add(label("IFSC Code"));
        form.add(ifscField);

        form.add(label("BPL Category"));
        form.add(bplBox);

        form.add(label("Disadvantaged Group"));
        form.add(disadvantageBox);

        form.add(label("Child is Homeless"));
        form.add(homelessBox);

        // 🔹 Next Button
        JButton nextBtn = new JButton("Next");
        nextBtn.setBackground(new Color(0, 150, 100));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        nextBtn.setOpaque(true);

        nextBtn.addActionListener(e -> {

            if (validateForm()) {

                // 🔥 Save temp data
                StudentData.bankName = bankField.getText();
                StudentData.branchName = branchField.getText();
                StudentData.accountNo = accountField.getText();
                StudentData.ifsc = ifscField.getText();

                StudentData.bpl = bplBox.getSelectedItem().toString();
                StudentData.disadvantage = disadvantageBox.getSelectedItem().toString();
                StudentData.homeless = homelessBox.getSelectedItem().toString();

                JOptionPane.showMessageDialog(this, "Step Completed ✅");

                // 🔥 NEXT SCREEN OPEN
                new DocumentsUploadForm();   // 👈 ye add kar

                dispose(); // 👈 current screen band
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

    // 🔹 Label
    private JLabel label(String t) {
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);
        return l;
    }

    // 🔹 Input Style
    private void style(JTextField f) {
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
    }

    private void styleBox(JComboBox<String> box) {
        box.setBackground(Color.WHITE);
        box.setForeground(Color.BLACK);
    }

    // 🔥 Validation
    private boolean validateForm() {

        // 🔥 Bank fields optional (no validation)

        // 🔥 Required dropdown checks
        if (bplBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select BPL Category ❌");
            return false;
        }

        if (disadvantageBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select Disadvantaged Group ❌");
            return false;
        }

        if (homelessBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select Homeless Option ❌");
            return false;
        }

        return true;
    }
}