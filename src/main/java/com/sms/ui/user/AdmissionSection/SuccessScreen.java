package com.sms.ui.user.AdmissionSection;

import com.sms.ui.user.MainDashboard;

import javax.swing.*;
import java.awt.*;

public class SuccessScreen extends JFrame {

    public SuccessScreen(String studentId) {

        setTitle("Success");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // 🔹 Center Content
        JPanel center = new JPanel(new GridLayout(4,1,10,10));
        center.setBackground(Color.WHITE);

        JLabel msg1 = new JLabel("Thank You", JLabel.CENTER);
        JLabel msg2 = new JLabel("Your Student Id has been Generated", JLabel.CENTER);
        JLabel msg3 = new JLabel("Your Student Id Is:", JLabel.CENTER);
        JLabel idLabel = new JLabel(studentId, JLabel.CENTER);

        msg1.setFont(new Font("Arial", Font.BOLD, 22));
        idLabel.setFont(new Font("Arial", Font.BOLD, 24));
        idLabel.setForeground(new Color(0, 120, 255));

        center.add(msg1);
        center.add(msg2);
        center.add(msg3);
        center.add(idLabel);

        // 🔹 Buttons Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);

        JButton dashboardBtn = new JButton("Go To Dashboard");
        JButton pdfBtn = new JButton("Download Admission Form");

        styleBtn(dashboardBtn, new Color(0,120,255));
        styleBtn(pdfBtn, new Color(0,150,100));

        // 🔥 Dashboard Action
        dashboardBtn.addActionListener(e -> {
            new MainDashboard();
            dispose();
        });

        // 🔥 PDF Upload + Generate
        pdfBtn.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();
            int res = chooser.showOpenDialog(null);

            if (res == JFileChooser.APPROVE_OPTION) {

                java.io.File template = chooser.getSelectedFile();

                generatePDF(template.getAbsolutePath(), studentId);
            }
        });

        btnPanel.add(dashboardBtn);
        btnPanel.add(pdfBtn);

        panel.add(center, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    // 🎨 Button Style
    private void styleBtn(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
    }

    // 🔥 PDF GENERATE WITH TEMPLATE + TEXT + IMAGE
//    private void generatePDF(String templatePath, String studentId) {
//
//        try {
//
//            com.itextpdf.text.pdf.PdfReader reader =
//                    new com.itextpdf.text.pdf.PdfReader(templatePath);
//
//            String output = System.getProperty("user.home") +
//                    "/Desktop/Admission_" + studentId + ".pdf";
//
//            com.itextpdf.text.pdf.PdfStamper stamper =
//                    new com.itextpdf.text.pdf.PdfStamper(reader,
//                            new java.io.FileOutputStream(output));
//
//            com.itextpdf.text.pdf.PdfContentByte cb =
//                    stamper.getOverContent(1);
//
//            com.itextpdf.text.pdf.BaseFont font =
//                    com.itextpdf.text.pdf.BaseFont.createFont();
//
//            cb.beginText();
//            cb.setFontAndSize(font, 10);
//
//            // 🔥 TOP ROW
//            cb.setTextMatrix(80, 700); // Admission No
//            cb.showText(studentId);
//
//            cb.setTextMatrix(200, 700); // Student Name
//            cb.showText(com.sms.utils.StudentData.name);
//
//            cb.setTextMatrix(420, 700); // Father Name
//            cb.showText(com.sms.utils.StudentData.fatherName);
//
//            // 🔥 SECOND ROW
//            cb.setTextMatrix(80, 640); // Mother Name
//            cb.showText(com.sms.utils.StudentData.motherName);
//
//            cb.setTextMatrix(200, 640); // DOB
//            cb.showText(com.sms.utils.StudentData.dob + "");
//
//            cb.setTextMatrix(350, 640); // Gender
//            cb.showText(com.sms.utils.StudentData.gender);
//
//            // 🔥 ADDRESS
//            cb.setTextMatrix(420, 600);
//            cb.showText(com.sms.utils.StudentData.village);
//
//            // 🔥 BANK
//            cb.setTextMatrix(150, 480);
//            cb.showText(com.sms.utils.StudentData.bankName);
//
//            cb.endText();
//
//            // 🖼 PHOTO (Right side box)
//            if (com.sms.utils.StudentData.photoPath != null) {
//
//                com.itextpdf.text.Image img =
//                        com.itextpdf.text.Image.getInstance(
//                                com.sms.utils.StudentData.photoPath
//                        );
//
//                img.scaleToFit(80, 80);
//                img.setAbsolutePosition(480, 600);
//
//                cb.addImage(img);
//            }
//
//            stamper.close();
//            reader.close();
//
//            JOptionPane.showMessageDialog(null, "PDF Generated on Desktop ✅");
//
//            java.awt.Desktop.getDesktop().open(new java.io.File(output));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    private void generatePDF(String templatePath, String studentId) {

        try {

            com.itextpdf.text.pdf.PdfReader reader =
                    new com.itextpdf.text.pdf.PdfReader(templatePath);

            String output = System.getProperty("user.home") +
                    "/Desktop/Admission_" + studentId + ".pdf";

            com.itextpdf.text.pdf.PdfStamper stamper =
                    new com.itextpdf.text.pdf.PdfStamper(reader,
                            new java.io.FileOutputStream(output));

            com.itextpdf.text.pdf.AcroFields form = stamper.getAcroFields();

            // 🔥 AUTO FIELD MATCH
            form.setField("student_name", com.sms.utils.StudentData.name);
            form.setField("father_name", com.sms.utils.StudentData.fatherName);
            form.setField("mother_name", com.sms.utils.StudentData.motherName);
            form.setField("dob", String.valueOf(com.sms.utils.StudentData.dob));

            // ✅ Lock fields (optional)
            stamper.setFormFlattening(true);

            stamper.close();
            reader.close();

            JOptionPane.showMessageDialog(null, "✅ PDF Auto Filled!");

            java.awt.Desktop.getDesktop().open(new java.io.File(output));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}