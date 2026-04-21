package com.sms.ui.user.AdmissionSection;

import com.sms.utils.Session;
import com.sms.utils.StudentData;


import javax.swing.*;
import java.awt.*;

public class AcademicForm extends JFrame {

    JComboBox<String> prevClassBox, presentClassBox, tcBox, mediumBox, proofBox, rteBox, categoryBox;

    public AcademicForm() {

        setTitle("Academic Details");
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
            new PermanentAddressForm();
            dispose();
        });

        JLabel title = new JLabel("Academic Details", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        topPanel.add(backBtn, BorderLayout.WEST);
        topPanel.add(title, BorderLayout.CENTER);

        // 🔹 Form
        JPanel form = new JPanel(new GridLayout(12, 1, 8, 8));
        form.setBackground(new Color(20, 20, 40));
        form.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        String[] classes = {"Nursery", "KG", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        String[] yesNo = {"Yes", "No"};
        String[] proofOptions = {"None", "Birth Certificate", "Aadhar Card"};
        String[] categories = {"None" ,"General", "OBC", "SC/ST"};

        prevClassBox = new JComboBox<>(classes);
        presentClassBox = new JComboBox<>(classes);
        tcBox = new JComboBox<>(yesNo);
        mediumBox = new JComboBox<>(new String[]{"English", "Bengali"});
        proofBox = new JComboBox<>(proofOptions);
        rteBox = new JComboBox<>(yesNo);
        categoryBox = new JComboBox<>(categories);


        style(prevClassBox);
        style(presentClassBox);
        style(tcBox);
        style(mediumBox);
        style(proofBox);
        style(rteBox);
        style(categoryBox);

        // 🔥 AUTO SET Present Class
        presentClassBox.setSelectedItem(StudentData.studentClass);

        // 🔥 AUTO SET Medium (school ke hisab se)
        if (Session.schoolName != null) {

            if (Session.schoolName.equalsIgnoreCase("Ideal Public School")) {
                mediumBox.setSelectedItem("English");
            }
            else if (Session.schoolName.equalsIgnoreCase("Dankuni Mission")) {
                mediumBox.setSelectedItem("Bengali");
            }
        }
        // 🔹 Add Fields
        form.add(label("Previous Class"));
        form.add(prevClassBox);

        form.add(label("Present Class"));
        form.add(presentClassBox);

        form.add(label("Transfer Certificate Submitted"));
        form.add(tcBox);

        form.add(label("Medium of Instruction"));
        form.add(mediumBox);

        form.add(label("Proof of Age Submitted"));
        form.add(proofBox);

        form.add(label("Category"));
        form.add(categoryBox);

        form.add(label("RTE (Free Education)"));
        form.add(rteBox);

        // 🔹 Next Button
        JButton nextBtn = new JButton("Next");
        nextBtn.setBackground(new Color(0, 150, 100));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        nextBtn.setOpaque(true);

        nextBtn.addActionListener(e -> {

            // 🔥 Save Data
            StudentData.previousClass = prevClassBox.getSelectedItem().toString();
            StudentData.presentClass = presentClassBox.getSelectedItem().toString();
            StudentData.tcSubmitted = tcBox.getSelectedItem().toString();
            StudentData.medium = mediumBox.getSelectedItem().toString();
            StudentData.proofOfAge = proofBox.getSelectedItem().toString();
            StudentData.rte = rteBox.getSelectedItem().toString();
            StudentData.category = categoryBox.getSelectedItem().toString();

            JOptionPane.showMessageDialog(this, "Step 5 Completed ✅");

            // 🔥 NEXT SCREEN OPEN
            new AdditionalDetailsForm();  // 👈 ye add kar

            dispose(); // 👈 current screen band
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

    private void style(JComboBox<String> box) {
        box.setBackground(Color.WHITE);
        box.setForeground(Color.BLACK);
    }
}