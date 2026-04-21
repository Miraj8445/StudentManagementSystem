package com.sms.ui.user.prospectus;

import com.sms.db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProspectScreen extends JFrame {

    JTextField nameField, fatherField, phoneField;

    public AddProspectScreen() {

        setTitle("Add Prospect");
        setSize(400, 350);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        nameField = new JTextField();
        fatherField = new JTextField();
        phoneField = new JTextField();

        panel.add(new JLabel("Name"));
        panel.add(nameField);

        panel.add(new JLabel("Father Name"));
        panel.add(fatherField);

        panel.add(new JLabel("Phone"));
        panel.add(phoneField);

        JButton saveBtn = new JButton("Save");

        saveBtn.addActionListener(e -> saveData());

        panel.add(saveBtn);

        add(panel);
        setVisible(true);
    }

    private void saveData() {
        try {
            Connection con = DBConnection.connect();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO prospects(name, father, phone) VALUES (?, ?, ?)"
            );

            ps.setString(1, nameField.getText());
            ps.setString(2, fatherField.getText());
            ps.setString(3, phoneField.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Saved ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}