package com.sms.ui.user.prospectus;

import com.sms.db.DBConnection;
import com.sms.utils.Session;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ProspectListScreen extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ProspectListScreen() {

        setTitle("Prospects List");
        setSize(600, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"ID","Name","Father","Phone"}, 0);
        table = new JTable(model);

        loadData();

        JButton deleteBtn = new JButton("Delete");
        JButton printBtn = new JButton("Print");
        JButton backBtn = new JButton("← Back");

        deleteBtn.addActionListener(e -> deleteRow());
        printBtn.addActionListener(e -> printTable());

        // 🔙 Back
        backBtn.addActionListener(e -> {
            new ProspectsScreen(); // 👈 wapas
            dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(backBtn);

        // 🔥 Only admin can see delete
        if (Session.role != null && Session.role.equals("admin")) {
            btnPanel.add(deleteBtn);
        }

        btnPanel.add(printBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadData() {
        try {
            Connection con = DBConnection.connect();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM prospects");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("father"),
                        rs.getString("phone")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteRow() {
        int row = table.getSelectedRow();

        if (row == -1) return;

        int id = (int) model.getValueAt(row, 0);

        try {
            Connection con = DBConnection.connect();
            PreparedStatement ps = con.prepareStatement("DELETE FROM prospects WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            model.removeRow(row);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void printTable() {
        try {
            table.print();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}