package com.sms.ui.user.prospectus;

import javax.swing.*;
import java.awt.*;

public class ProspectsScreen extends JFrame {

    public ProspectsScreen() {

        setTitle("Prospects");
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(2, 1, 20, 20));
        panel.setBackground(new Color(20, 20, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JButton viewBtn = createButton("View Prospects");
        JButton addBtn = createButton("Add Prospect");

        viewBtn.addActionListener(e -> new ProspectListScreen());
        addBtn.addActionListener(e -> new AddProspectScreen());

        panel.add(viewBtn);
        panel.add(addBtn);

        add(panel);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(0, 120, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setOpaque(true);
        return btn;
    }
}