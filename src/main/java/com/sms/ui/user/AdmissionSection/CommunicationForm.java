package com.sms.ui.user.AdmissionSection;

import com.sms.utils.StudentData;

import javax.swing.*;
import java.awt.*;

public class CommunicationForm extends JFrame {

    JTextField villageField, postField, psField, districtField, stateField, pinField;

    public CommunicationForm() {

        setTitle("Communication Details");
        setSize(500, 500);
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
            new ParentForm();
            dispose();
        });

        JLabel title = new JLabel("Current Communication Details", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Form
        JPanel form = new JPanel(new GridLayout(12, 1, 8, 8));
        form.setBackground(new Color(20, 20, 40));
        form.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        villageField = new JTextField();
        postField = new JTextField();
        psField = new JTextField();
        districtField = new JTextField();
        stateField = new JTextField();
        pinField = new JTextField();

        style(villageField);
        style(postField);
        style(psField);
        style(districtField);
        style(stateField);
        style(pinField);

        // 🔥 PIN → number only
        pinField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) {
                    e.consume();
                }
            }
        });

        // 🔹 Add Fields
        form.add(label("Village"));
        form.add(villageField);

        form.add(label("Post"));
        form.add(postField);

        form.add(label("P.S"));
        form.add(psField);

        form.add(label("District"));
        form.add(districtField);

        form.add(label("State"));
        form.add(stateField);

        form.add(label("Pin Code"));
        form.add(pinField);

        // 🔹 Next Button
        JButton nextBtn = new JButton("Next");
        nextBtn.setBackground(new Color(0, 150, 100));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        nextBtn.setOpaque(true);

        nextBtn.addActionListener(e -> {

            if (validateForm()) {

                // 🔥 temp save
                StudentData.village = villageField.getText();
                StudentData.post = postField.getText();
                StudentData.ps = psField.getText();
                StudentData.district = districtField.getText();
                StudentData.state = stateField.getText();
                StudentData.pin = pinField.getText();

                new PermanentAddressForm();
                dispose();

                // 👉 next step (ya preview later)
                // new NextForm();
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

        if (villageField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Village required ❌");
            return false;
        }

        if (postField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Post required ❌");
            return false;
        }

        if (psField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "P.S required ❌");
            return false;
        }

        if (districtField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "District required ❌");
            return false;
        }

        if (stateField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "State required ❌");
            return false;
        }

        if (pinField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pin Code required ❌");
            return false;
        }

        return true;
    }
}