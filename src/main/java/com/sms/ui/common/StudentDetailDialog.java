package com.sms.ui.common;

import com.sms.db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDetailDialog extends JDialog {

    private String studentDbId;

    public StudentDetailDialog(Frame owner, String dbId) {
        super(owner, "Student Details", true);
        this.studentDbId = dbId;

        setSize(800, 700);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        loadAndDisplayData(mainPanel);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        JPanel btnPanel = new JPanel();
        btnPanel.add(closeBtn);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadAndDisplayData(JPanel mainPanel) {
        try (Connection con = DBConnection.connect()) {
            String sql = "SELECT * FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, studentDbId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Header with Photo and Basic Info
                JPanel headerPanel = new JPanel(new BorderLayout(20, 0));
                headerPanel.setBackground(Color.WHITE);
                headerPanel.setMaximumSize(new Dimension(800, 150));

                // Photo
                String photoPath = rs.getString("photo_path");
                JLabel photoLabel = createPhotoLabel(photoPath);
                headerPanel.add(photoLabel, BorderLayout.WEST);

                // Basic Info next to photo
                JPanel basicInfo = new JPanel(new GridLayout(3, 1));
                basicInfo.setBackground(Color.WHITE);
                JLabel nameLabel = new JLabel(rs.getString("name"));
                nameLabel.setFont(new Font("Arial", Font.BOLD, 24));
                JLabel idLabel = new JLabel("ID: " + rs.getString("student_id"));
                idLabel.setFont(new Font("Arial", Font.PLAIN, 16));
                JLabel classLabel = new JLabel("Class: " + rs.getString("present_class"));
                classLabel.setFont(new Font("Arial", Font.PLAIN, 16));

                basicInfo.add(nameLabel);
                basicInfo.add(idLabel);
                basicInfo.add(classLabel);
                headerPanel.add(basicInfo, BorderLayout.CENTER);

                mainPanel.add(headerPanel);
                mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

                // Details Sections
                mainPanel.add(createSection("Personal & Parents Details", new String[][]{
                        {"DOB:", com.sms.utils.DateUtils.formatDate(com.sms.utils.DateUtils.parseDate(rs.getString("dob")))},
                        {"Gender:", rs.getString("gender")},
                        {"Aadhar:", rs.getString("aadhar")},
                        {"Father's Name:", rs.getString("father_name")},
                        {"Father's Aadhar:", rs.getString("father_aadhar")},
                        {"Mother's Name:", rs.getString("mother_name")},
                        {"Mother's Aadhar:", rs.getString("mother_aadhar")}
                }));

                mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

                mainPanel.add(createSection("Communication Details", new String[][]{
                        {"Contact:", rs.getString("contact")},
                        {"WhatsApp:", rs.getString("whatsapp")},
                        {"Present Address:", rs.getString("village") + ", " + rs.getString("post") + ", " + rs.getString("ps") + ", " + rs.getString("district") + ", " + rs.getString("state") + " - " + rs.getString("pin")},
                        {"Permanent Address:", rs.getString("p_village") + ", " + rs.getString("p_post") + ", " + rs.getString("p_ps") + ", " + rs.getString("p_district") + ", " + rs.getString("p_state") + " - " + rs.getString("p_pin")}
                }));

                mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

                mainPanel.add(createSection("Bank Details", new String[][]{
                        {"Bank Name:", rs.getString("bank_name")},
                        {"Branch:", rs.getString("branch_name")},
                        {"Account No:", rs.getString("account_no")},
                        {"IFSC:", rs.getString("ifsc")}
                }));

                mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

                mainPanel.add(createSection("Academic & Others", new String[][]{
                        {"Previous Class:", rs.getString("previous_class")},
                        {"Medium:", rs.getString("medium")},
                        {"Category:", rs.getString("category")},
                        {"BPL:", rs.getString("bpl")},
                        {"RTE:", rs.getString("rte")}
                }));

            } else {
                mainPanel.add(new JLabel("No data found for this student."));
            }

        } catch (Exception e) {
            e.printStackTrace();
            mainPanel.add(new JLabel("Error loading details: " + e.getMessage()));
        }
    }

    private JPanel createSection(String title, String[][] details) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)), title));

        JPanel content = new JPanel(new GridLayout(0, 2, 10, 5));
        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (String[] detail : details) {
            JLabel key = new JLabel(detail[0]);
            key.setFont(new Font("Arial", Font.BOLD, 12));
            JLabel value = new JLabel(detail[1] == null || detail[1].isEmpty() ? "N/A" : detail[1]);
            value.setFont(new Font("Arial", Font.PLAIN, 12));
            content.add(key);
            content.add(value);
        }

        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private JLabel createPhotoLabel(String path) {
        JLabel label = new JLabel();
        label.setPreferredSize(new Dimension(120, 150));
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setToolTipText("Click to preview");
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (path != null && new File(path).exists()) {
            ImageIcon icon = new ImageIcon(new ImageIcon(path).getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH));
            label.setIcon(icon);

            label.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    showPhotoPreview(path);
                }
            });
        } else {
            label.setText("No Photo");
        }

        return label;
    }

    private void showPhotoPreview(String path) {
        JDialog previewDialog = new JDialog(this, "Photo Preview", true);
        previewDialog.setLayout(new BorderLayout());

        ImageIcon fullIcon = new ImageIcon(path);
        // Scale to fit screen if too large
        Image img = fullIcon.getImage();
        int width = img.getWidth(null);
        int height = img.getHeight(null);

        if (width > 800 || height > 800) {
            double scale = Math.min(800.0 / width, 800.0 / height);
            width = (int) (width * scale);
            height = (int) (height * scale);
            img = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            fullIcon = new ImageIcon(img);
        }

        JLabel imgLabel = new JLabel(fullIcon);
        previewDialog.add(new JScrollPane(imgLabel), BorderLayout.CENTER);
        previewDialog.pack();
        previewDialog.setLocationRelativeTo(this);
        previewDialog.setVisible(true);
    }
}
