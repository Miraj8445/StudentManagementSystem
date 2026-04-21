package com.sms.ui.user.AdmissionSection;

import com.sms.utils.StudentData;

import javax.swing.*;
import java.awt.*;

public class PermanentAddressForm extends JFrame {

    JTextField villageField, postField, psField, districtField, stateField, pinField;

    public PermanentAddressForm() {

        setTitle("Permanent Address");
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
            new CommunicationForm();
            dispose();
        });

        JLabel title = new JLabel("Permanent Address (Optional)", JLabel.CENTER);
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

            // 🔥 Optional → direct save (no validation)
            StudentData.p_village = villageField.getText();
            StudentData.p_post = postField.getText();
            StudentData.p_ps = psField.getText();
            StudentData.p_district = districtField.getText();
            StudentData.p_state = stateField.getText();
            StudentData.p_pin = pinField.getText();

            JOptionPane.showMessageDialog(this, "Step 4 Completed ✅");

            new AcademicForm();
            dispose();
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
}