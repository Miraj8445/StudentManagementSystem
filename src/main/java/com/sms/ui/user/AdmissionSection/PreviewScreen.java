package com.sms.ui.user.AdmissionSection;

import com.sms.utils.StudentData;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PreviewScreen extends JFrame {

    public PreviewScreen() {

        setTitle("Preview");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(20, 20, 40));

        // 🔹 Title
        JLabel title = new JLabel("Student Preview", JLabel.CENTER);
        title.setForeground(Color.YELLOW);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // 🔹 Content Panel
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        content.add(section("Student Details",
                "Name: " + StudentData.name,
                "Father: " + StudentData.fatherName,
                "Class: " + StudentData.presentClass,
                "Gender: " + StudentData.gender
        ));

        content.add(section("Contact",
                "Phone: " + StudentData.contact,
                "WhatsApp: " + StudentData.whatsapp
        ));

        content.add(section("Address",
                "Village: " + StudentData.village,
                "Post: " + StudentData.post,
                "State: " + StudentData.state
        ));

        content.add(section("Academic",
                "Previous Class: " + StudentData.previousClass,
                "Present Class: " + StudentData.presentClass,
                "Medium: " + StudentData.medium
        ));

        content.add(section("Additional",
                "Bank: " + StudentData.bankName,
                "BPL: " + StudentData.bpl
        ));

        content.add(section("Documents",
                "Photo: " + getFileName(StudentData.photoPath),
                "Birth Cert: " + getFileName(StudentData.birthCertPath),
                "Aadhar: " + getFileName(StudentData.aadharPath),
                "TC: " + getFileName(StudentData.tcPath)
        ));

        JScrollPane scroll = new JScrollPane(content);

        // 🔹 Buttons
        JButton backBtn = new JButton("← Back");
        JButton submitBtn = new JButton("Final Submit");

        styleBtn(backBtn, new Color(200, 60, 60));
        styleBtn(submitBtn, new Color(0, 150, 100));

        backBtn.addActionListener(e -> {
            new DocumentsUploadForm();
            dispose();
        });

        submitBtn.addActionListener(e -> {

            // 🔥 ID Generate
            String studentId = com.sms.utils.StudentIdGenerator.generateId();

            // 🔥 Save DB
            saveStudent(studentId);

            // 🔥 Next Screen
            new SuccessScreen(studentId);

            dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(20, 20, 40));
        btnPanel.add(backBtn);
        btnPanel.add(submitBtn);

        main.add(title, BorderLayout.NORTH);
        main.add(scroll, BorderLayout.CENTER);
        main.add(btnPanel, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    // 🔥 Section UI
    private JPanel section(String title, String... data) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.setBackground(Color.WHITE);

        for (String d : data) {
            JLabel lbl = new JLabel(d);
            lbl.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            panel.add(lbl);
        }

        return panel;
    }

    // 🔥 Button Style
    private void styleBtn(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
    }

    // 🔥 File Name Helper
    private String getFileName(String path) {
        if (path == null) return "Not Uploaded";
        return new File(path).getName();
    }
    private void saveStudent(String studentId) {

        System.out.println("SAVE START");
        String sql = "INSERT INTO students (" +
                "student_id, name, dob, gender, aadhar, contact, whatsapp," +
                "father_name, father_aadhar, mother_name, mother_aadhar," +
                "village, post, ps, district, state, pin," +
                "p_village, p_post, p_ps, p_district, p_state, p_pin," +
                "previous_class, present_class, tc_submitted, medium, proof_of_age, category, rte," +
                "bank_name, branch_name, account_no, ifsc, bpl, disadvantage, homeless," +
                "photo_path, birth_cert_path, aadhar_path, tc_path" +
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (java.sql.Connection con = com.sms.db.DBConnection.connect();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

            int i = 1;

            ps.setString(i++, studentId);

            ps.setString(i++, StudentData.name);
            ps.setString(i++, com.sms.utils.DateUtils.formatDate(StudentData.dob));
            ps.setString(i++, StudentData.gender);
            ps.setString(i++, StudentData.aadhar);
            ps.setString(i++, StudentData.contact);
            ps.setString(i++, StudentData.whatsapp);

            ps.setString(i++, StudentData.fatherName);
            ps.setString(i++, StudentData.fatherAadhar);
            ps.setString(i++, StudentData.motherName);
            ps.setString(i++, StudentData.motherAadhar);

            ps.setString(i++, StudentData.village);
            ps.setString(i++, StudentData.post);
            ps.setString(i++, StudentData.ps);
            ps.setString(i++, StudentData.district);
            ps.setString(i++, StudentData.state);
            ps.setString(i++, StudentData.pin);

            ps.setString(i++, StudentData.p_village);
            ps.setString(i++, StudentData.p_post);
            ps.setString(i++, StudentData.p_ps);
            ps.setString(i++, StudentData.p_district);
            ps.setString(i++, StudentData.p_state);
            ps.setString(i++, StudentData.p_pin);

            ps.setString(i++, StudentData.previousClass);
            ps.setString(i++, StudentData.presentClass);
            ps.setString(i++, StudentData.tcSubmitted);
            ps.setString(i++, StudentData.medium);
            ps.setString(i++, StudentData.proofOfAge);
            ps.setString(i++, StudentData.category);
            ps.setString(i++, StudentData.rte);

            ps.setString(i++, StudentData.bankName);
            ps.setString(i++, StudentData.branchName);
            ps.setString(i++, StudentData.accountNo);
            ps.setString(i++, StudentData.ifsc);
            ps.setString(i++, StudentData.bpl);
            ps.setString(i++, StudentData.disadvantage);
            ps.setString(i++, StudentData.homeless);

            ps.setString(i++, StudentData.photoPath);
            ps.setString(i++, StudentData.birthCertPath);
            ps.setString(i++, StudentData.aadharPath);
            ps.setString(i++, StudentData.tcPath);

            int rows = ps.executeUpdate();

            System.out.println("Rows inserted: " + rows);

            JOptionPane.showMessageDialog(null, "Full Data Saved ✅");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}