package com.sms.ui.user.result;

import com.sms.utils.Session;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ResultForm extends JFrame {

    JTextField nameField, classField, sectionField;
    JTable table;
    DefaultTableModel model;

    JLabel totalLabel;
    JPanel rightPanel;
    JLabel nameLabel, classLabel, sectionLabel;

    public ResultForm(String selectedClass) {

        setTitle("Result Generate");
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Color.WHITE);

        // ================= TOP PANEL =================
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JLabel school = new JLabel(Session.schoolName, JLabel.CENTER);
        school.setFont(new Font("Arial", Font.BOLD, 20));
        school.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        topPanel.add(school, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        form.setBackground(Color.WHITE);

        nameField = new JTextField();
        classField = new JTextField(selectedClass);
        classField.setEditable(false);
        sectionField = new JTextField();

        form.add(new JLabel("Student Name"));
        form.add(nameField);

        form.add(new JLabel("Class"));
        form.add(classField);

        form.add(new JLabel("Section"));
        form.add(sectionField);

        topPanel.add(form, BorderLayout.CENTER);

        main.add(topPanel, BorderLayout.NORTH);

        // ================= TABLE =================
        String[] columns = {"Subject", "Full Marks", "Written", "Project"};

        Object[][] data = {
                {"English", "100", "", ""},
                {"Math", "100", "", ""}
        };

        model = new DefaultTableModel(data, columns);
        table = new JTable(model);

        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(table);
        main.add(scroll, BorderLayout.CENTER);

        // ================= AUTO TOTAL =================
        model.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                calculate();
            }
        });

        // ================= RIGHT PANEL =================
        rightPanel = new JPanel(new GridLayout(3, 1));
        rightPanel.setPreferredSize(new Dimension(220, 0));

        nameLabel = new JLabel("Name: ");
        classLabel = new JLabel("Class: ");
        sectionLabel = new JLabel("Section: ");

        nameLabel.setFont(new Font("Arial", Font.BOLD, 13));
        classLabel.setFont(new Font("Arial", Font.BOLD, 13));
        sectionLabel.setFont(new Font("Arial", Font.BOLD, 13));

        rightPanel.add(nameLabel);
        rightPanel.add(classLabel);
        rightPanel.add(sectionLabel);

        rightPanel.setVisible(false);

        main.add(rightPanel, BorderLayout.EAST);

        // ================= BOTTOM =================
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton addBtn = new JButton("+ Add Subject");
        JButton saveBtn = new JButton("Save Result");

        totalLabel = new JLabel("Total: 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(Color.RED);
        totalLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        styleBtn(addBtn);
        styleBtn(saveBtn);

        bottom.add(addBtn);
        bottom.add(totalLabel);
        bottom.add(saveBtn);

        main.add(bottom, BorderLayout.SOUTH);

        add(main);

        // ================= ACTIONS =================

        addBtn.addActionListener(e -> {
            model.addRow(new Object[]{"", "", "", ""});
        });

        totalLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                nameLabel.setText("Name: " + nameField.getText());
                classLabel.setText("Class: " + classField.getText());
                sectionLabel.setText("Section: " + sectionField.getText());

                rightPanel.setVisible(true);
            }
        });

        saveBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Result Saved ✅");
        });

        setVisible(true);
    }

    // ================= TOTAL =================
    private void calculate() {

        int total = 0;

        for (int i = 0; i < model.getRowCount(); i++) {

            int w = 0;
            int p = 0;

            try {
                w = Integer.parseInt(model.getValueAt(i, 2).toString());
            } catch (Exception ignored) {}

            try {
                p = Integer.parseInt(model.getValueAt(i, 3).toString());
            } catch (Exception ignored) {}

            total += (w + p);
        }

        totalLabel.setText("Total: " + total);
    }

    // ================= STYLE =================
    private void styleBtn(JButton btn) {
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
    }
}