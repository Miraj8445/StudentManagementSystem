package com.sms.ui.admin;

import com.sms.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClassWiseStudentPanel extends JPanel {

    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JLabel countLabel;

    private String forcedSchoolName = null;
    private String currentClass = "Nursery";

    private boolean isAdmin;

    public ClassWiseStudentPanel(String forcedSchoolName, boolean isAdmin) {
        this.forcedSchoolName = forcedSchoolName;
        this.isAdmin = isAdmin;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));

        // 🔹 TOP PANEL: Class Buttons
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Class-Wise Student Data");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 204));
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel classButtonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        classButtonsPanel.setBackground(Color.WHITE);

        String[] classes = {"Nursery", "LKG", "UKG", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        
        for (String cls : classes) {
            JButton btn = new JButton(cls);
            btn.setBackground(new Color(0, 120, 255));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial", Font.BOLD, 12));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
            btn.setOpaque(true);

            btn.addActionListener(e -> {
                loadStudentData(cls);
            });

            classButtonsPanel.add(btn);
        }

        // Horizontal scroll for buttons if there are too many
        JScrollPane btnScroll = new JScrollPane(classButtonsPanel);
        btnScroll.setBorder(null);
        btnScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        btnScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        
        topPanel.add(btnScroll, BorderLayout.CENTER);

        countLabel = new JLabel("Total Students: 0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 14));
        countLabel.setForeground(new Color(200, 60, 60));
        topPanel.add(countLabel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // 🔹 CENTER PANEL: JTable
        String[] columns = {
            "ID", "Student ID", "Name", "Father's Name", "Mother's Name", 
            "DOB", "Gender", "Contact", "WhatsApp", "Aadhar", 
            "Address", "Bank", "Account No", "IFSC", "Photo"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only table
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(25);
        studentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        studentTable.getTableHeader().setBackground(new Color(230, 230, 230));

        JScrollPane tableScroll = new JScrollPane(studentTable);
        tableScroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(tableScroll, BorderLayout.CENTER);

        // Mouse listener for photo preview and double click
        studentTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int column = studentTable.columnAtPoint(e.getPoint());
                int row = studentTable.rowAtPoint(e.getPoint());
                
                if (row != -1 && column != -1) {
                    // Check if photo column clicked (Index 14)
                    if (column == 14) {
                        String dbId = tableModel.getValueAt(row, 0).toString();
                        showPhotoPreviewById(dbId);
                    } else if (e.getClickCount() == 2) {
                        openStudentDetails();
                    }
                }
            }
        });

        // 🔹 BOTTOM PANEL: Actions
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottomPanel.setBackground(new Color(245, 245, 245));

        JButton viewDetailsBtn = new JButton("View Full Details");
        viewDetailsBtn.setBackground(new Color(52, 152, 219)); // Blue
        viewDetailsBtn.setForeground(Color.WHITE);
        viewDetailsBtn.setFont(new Font("Arial", Font.BOLD, 12));
        viewDetailsBtn.setFocusPainted(false);
        viewDetailsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewDetailsBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        viewDetailsBtn.setOpaque(true);

        viewDetailsBtn.addActionListener(e -> openStudentDetails());

        bottomPanel.add(viewDetailsBtn);

        if (this.isAdmin) {
            JButton editBtn = new JButton("Edit Selected Student");
            editBtn.setBackground(new Color(243, 156, 18)); // Orange
            editBtn.setForeground(Color.WHITE);
            editBtn.setFont(new Font("Arial", Font.BOLD, 12));
            editBtn.setFocusPainted(false);
            editBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            editBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
            editBtn.setOpaque(true);

            JButton deleteBtn = new JButton("Delete Selected Student");
            deleteBtn.setBackground(new Color(200, 60, 60)); // Red
            deleteBtn.setForeground(Color.WHITE);
            deleteBtn.setFont(new Font("Arial", Font.BOLD, 12));
            deleteBtn.setFocusPainted(false);
            deleteBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            deleteBtn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
            deleteBtn.setOpaque(true);

            editBtn.addActionListener(e -> {
                int selectedRow = studentTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(this, "Please select a student from the table to edit.");
                    return;
                }
                String dbId = tableModel.getValueAt(selectedRow, 0).toString();
                Window parent = SwingUtilities.getWindowAncestor(this);
                Frame frame = (parent instanceof Frame) ? (Frame) parent : null;
                EditStudentDialog dialog = new EditStudentDialog(frame, dbId);
                if (dialog.isSaved()) {
                    loadStudentData(currentClass); // Refresh table
                }
            });

            deleteBtn.addActionListener(e -> {
                int selectedRow = studentTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(this, "Please select a student from the table to delete.");
                    return;
                }

                String dbId = tableModel.getValueAt(selectedRow, 0).toString();
                String studentName = tableModel.getValueAt(selectedRow, 2).toString();

                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete student: " + studentName + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    deleteStudent(dbId);
                }
            });

            bottomPanel.add(editBtn);
            bottomPanel.add(deleteBtn);
        }
        add(bottomPanel, BorderLayout.SOUTH);

        // Load default or empty initially
        loadStudentData("Nursery");
    }

    private void loadStudentData(String className) {
        this.currentClass = className; // save for refresh
        tableModel.setRowCount(0); // Clear old data

        try (Connection con = DBConnection.connect()) {
            
            String sql;
            PreparedStatement ps;

            // Decide prefix based on school
            String prefix = "";
            String schoolToUse = (forcedSchoolName != null) ? forcedSchoolName : com.sms.utils.Session.schoolName;

            if (schoolToUse != null && !schoolToUse.isEmpty()) {
                prefix = schoolToUse.equals("Ideal Public School") ? "IPS" : "DM";
            }

            if (prefix.isEmpty()) {
                // For admin (if no school selected), maybe show all, or filter via dropdown later
                sql = "SELECT * FROM students WHERE present_class = ?";
                ps = con.prepareStatement(sql);
                ps.setString(1, className);
            } else {
                // Filter by school's student_id prefix
                sql = "SELECT * FROM students WHERE present_class = ? AND student_id LIKE ?";
                ps = con.prepareStatement(sql);
                ps.setString(1, className);
                ps.setString(2, prefix + "%");
            }

            ResultSet rs = ps.executeQuery();
            int count = 0;

            while (rs.next()) {
                String id = rs.getString("id");
                String studentId = rs.getString("student_id");
                String name = rs.getString("name");
                String fatherName = rs.getString("father_name");
                String motherName = rs.getString("mother_name");
                String dob = com.sms.utils.DateUtils.formatDate(com.sms.utils.DateUtils.parseDate(rs.getString("dob")));
                String gender = rs.getString("gender");
                String contact = rs.getString("contact");
                String whatsapp = rs.getString("whatsapp");
                String aadhar = rs.getString("aadhar");
                String address = rs.getString("village") + ", " + rs.getString("post");
                String bank = rs.getString("bank_name");
                String acc = rs.getString("account_no");
                String ifsc = rs.getString("ifsc");
                String photoPath = rs.getString("photo_path");
                
                String photoStatus = (photoPath != null && !photoPath.isEmpty()) ? "View Photo" : "No Photo";

                tableModel.addRow(new Object[]{
                    id, studentId, name, fatherName, motherName, 
                    dob, gender, contact, whatsapp, aadhar, 
                    address, bank, acc, ifsc, photoStatus
                });
                count++;
            }

            countLabel.setText("Class " + className + " - Total Students: " + count);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data for class: " + className + "\n" + e.getMessage());
        }
    }

    private void openStudentDetails() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student from the table.");
            return;
        }
        String dbId = tableModel.getValueAt(selectedRow, 0).toString();
        showDetailsById(dbId);
    }

    private void showDetailsById(String dbId) {
        Window parentWindow = SwingUtilities.getWindowAncestor(this);
        if (parentWindow instanceof Frame) {
            new com.sms.ui.common.StudentDetailDialog((Frame) parentWindow, dbId);
        } else {
            new com.sms.ui.common.StudentDetailDialog(null, dbId);
        }
    }

    private void showPhotoPreviewById(String dbId) {
        try (Connection con = DBConnection.connect()) {
            PreparedStatement ps = con.prepareStatement("SELECT photo_path FROM students WHERE id = ?");
            ps.setString(1, dbId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String path = rs.getString("photo_path");
                if (path != null && new java.io.File(path).exists()) {
                    showImageDialog(path);
                } else {
                    JOptionPane.showMessageDialog(this, "Photo not available.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showImageDialog(String path) {
        JDialog previewDialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Photo Preview", true);
        previewDialog.setLayout(new BorderLayout());

        ImageIcon fullIcon = new ImageIcon(path);
        Image img = fullIcon.getImage();
        int width = img.getWidth(null);
        int height = img.getHeight(null);

        if (width > 600 || height > 600) {
            double scale = Math.min(600.0 / width, 600.0 / height);
            img = img.getScaledInstance((int)(width * scale), (int)(height * scale), Image.SCALE_SMOOTH);
            fullIcon = new ImageIcon(img);
        }

        JLabel imgLabel = new JLabel(fullIcon);
        previewDialog.add(new JScrollPane(imgLabel), BorderLayout.CENTER);
        previewDialog.pack();
        previewDialog.setLocationRelativeTo(this);
        previewDialog.setVisible(true);
    }

    private void deleteStudent(String dbId) {
        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id = ?")) {
            
            ps.setString(1, dbId);
            int rows = ps.executeUpdate();
            
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Student deleted successfully.");
                loadStudentData(currentClass); // refresh table
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete student.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting student: " + e.getMessage());
        }
    }
}
