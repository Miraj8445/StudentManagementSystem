package com.sms.ui.admin;

import com.sms.db.DBConnection;
import com.toedter.calendar.JDateChooser;
import com.sms.utils.DateUtils;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EditStudentDialog extends JDialog {

    private String dbId;
    private boolean saved = false;

    // Form Fields
    private JTextField nameF, aadharF, contactF, whatsappF;
    private JDateChooser dobChooser;
    private JComboBox<String> genderCB;
    private JTextField fatherNameF, fatherAadharF, motherNameF, motherAadharF;
    private JTextField villageF, postF, psF, districtF, stateF, pinF;
    private JTextField pVillageF, pPostF, pPsF, pDistrictF, pStateF, pPinF;
    private JTextField prevClassF, presClassF, mediumF, categoryF, rteF;
    private JTextField bankNameF, branchF, accNoF, ifscF, bplF;
    private JTextField photoPathF, aadharPathF, tcPathF, birthCertPathF;

    public EditStudentDialog(Frame owner, String dbId) {
        super(owner, "Edit Student Details", true);
        this.dbId = dbId;
        setSize(900, 750);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Personal & Parents", createPersonalPanel());
        tabs.addTab("Address", createAddressPanel());
        tabs.addTab("Academic & Documents", createAcademicPanel());
        tabs.addTab("Bank Details", createBankPanel());

        add(tabs, BorderLayout.CENTER);

        // Footer Buttons
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setBackground(new Color(39, 174, 96));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));

        JButton cancelBtn = new JButton("Cancel");

        saveBtn.addActionListener(e -> saveChanges());
        cancelBtn.addActionListener(e -> dispose());

        footer.add(saveBtn);
        footer.add(cancelBtn);
        add(footer, BorderLayout.SOUTH);

        loadData();
        setVisible(true);
    }

    private JPanel createPersonalPanel() {
        JPanel p = new JPanel(new GridLayout(0, 2, 20, 15));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        nameF = new JTextField();
        dobChooser = new JDateChooser();
        dobChooser.setDateFormatString("dd-MMM-yyyy");
        genderCB = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        aadharF = new JTextField();
        contactF = new JTextField();
        whatsappF = new JTextField();

        fatherNameF = new JTextField();
        fatherAadharF = new JTextField();
        motherNameF = new JTextField();
        motherAadharF = new JTextField();

        addField(p, "Student Name:", nameF);
        addField(p, "Date of Birth:", dobChooser);
        addField(p, "Gender:", genderCB);
        addField(p, "Aadhar Number:", aadharF);
        addField(p, "Contact Number:", contactF);
        addField(p, "WhatsApp Number:", whatsappF);
        
        p.add(new JSeparator()); p.add(new JSeparator());

        addField(p, "Father's Name:", fatherNameF);
        addField(p, "Father's Aadhar:", fatherAadharF);
        addField(p, "Mother's Name:", motherNameF);
        addField(p, "Mother's Aadhar:", motherAadharF);

        return p;
    }

    private JPanel createAddressPanel() {
        JPanel main = new JPanel(new GridLayout(1, 2, 10, 0));
        
        // Present Address
        JPanel pres = new JPanel(new GridLayout(0, 2, 10, 10));
        pres.setBorder(BorderFactory.createTitledBorder("Present Address"));
        villageF = new JTextField(); postF = new JTextField(); psF = new JTextField();
        districtF = new JTextField(); stateF = new JTextField(); pinF = new JTextField();
        
        addField(pres, "Village/Street:", villageF);
        addField(pres, "Post Office:", postF);
        addField(pres, "Police Station:", psF);
        addField(pres, "District:", districtF);
        addField(pres, "State:", stateF);
        addField(pres, "PIN Code:", pinF);

        // Permanent Address
        JPanel perm = new JPanel(new GridLayout(0, 2, 10, 10));
        perm.setBorder(BorderFactory.createTitledBorder("Permanent Address"));
        pVillageF = new JTextField(); pPostF = new JTextField(); pPsF = new JTextField();
        pDistrictF = new JTextField(); pStateF = new JTextField(); pPinF = new JTextField();

        addField(perm, "Village/Street:", pVillageF);
        addField(perm, "Post Office:", pPostF);
        addField(perm, "Police Station:", pPsF);
        addField(perm, "District:", pDistrictF);
        addField(perm, "State:", pStateF);
        addField(perm, "PIN Code:", pPinF);

        main.add(pres);
        main.add(perm);
        return main;
    }

    private JPanel createAcademicPanel() {
        JPanel p = new JPanel(new GridLayout(0, 2, 20, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        prevClassF = new JTextField(); presClassF = new JTextField();
        mediumF = new JTextField(); categoryF = new JTextField(); rteF = new JTextField();
        
        photoPathF = new JTextField(); aadharPathF = new JTextField();
        tcPathF = new JTextField(); birthCertPathF = new JTextField();

        addField(p, "Previous Class:", prevClassF);
        addField(p, "Present Class:", presClassF);
        addField(p, "Medium:", mediumF);
        addField(p, "Category:", categoryF);
        addField(p, "RTE Status:", rteF);

        p.add(new JSeparator()); p.add(new JSeparator());

        addFileField(p, "Photo Path:", photoPathF);
        addFileField(p, "Aadhar Doc Path:", aadharPathF);
        addFileField(p, "TC Path:", tcPathF);
        addFileField(p, "Birth Cert Path:", birthCertPathF);

        return p;
    }

    private JPanel createBankPanel() {
        JPanel p = new JPanel(new GridLayout(0, 2, 20, 15));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        bankNameF = new JTextField(); branchF = new JTextField();
        accNoF = new JTextField(); ifscF = new JTextField(); bplF = new JTextField();

        addField(p, "Bank Name:", bankNameF);
        addField(p, "Branch Name:", branchF);
        addField(p, "Account Number:", accNoF);
        addField(p, "IFSC Code:", ifscF);
        addField(p, "BPL Status:", bplF);

        return p;
    }

    private void addField(JPanel p, String label, JComponent field) {
        p.add(new JLabel(label));
        p.add(field);
    }

    private void addFileField(JPanel p, String label, JTextField pathField) {
        p.add(new JLabel(label));
        JPanel row = new JPanel(new BorderLayout(5, 0));
        row.add(pathField, BorderLayout.CENTER);
        JButton browse = new JButton("...");
        browse.addActionListener(e -> {
            JFileChooser jfc = new JFileChooser();
            if (jfc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                pathField.setText(jfc.getSelectedFile().getAbsolutePath());
            }
        });
        row.add(browse, BorderLayout.EAST);
        p.add(row);
    }

    private void loadData() {
        try (Connection con = DBConnection.connect()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE id = ?");
            ps.setString(1, dbId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nameF.setText(rs.getString("name"));
                dobChooser.setDate(DateUtils.parseDate(rs.getString("dob")));
                genderCB.setSelectedItem(rs.getString("gender"));
                aadharF.setText(rs.getString("aadhar"));
                contactF.setText(rs.getString("contact"));
                whatsappF.setText(rs.getString("whatsapp"));

                fatherNameF.setText(rs.getString("father_name"));
                fatherAadharF.setText(rs.getString("father_aadhar"));
                motherNameF.setText(rs.getString("mother_name"));
                motherAadharF.setText(rs.getString("mother_aadhar"));

                villageF.setText(rs.getString("village"));
                postF.setText(rs.getString("post"));
                psF.setText(rs.getString("ps"));
                districtF.setText(rs.getString("district"));
                stateF.setText(rs.getString("state"));
                pinF.setText(rs.getString("pin"));

                pVillageF.setText(rs.getString("p_village"));
                pPostF.setText(rs.getString("p_post"));
                pPsF.setText(rs.getString("p_ps"));
                pDistrictF.setText(rs.getString("p_district"));
                pStateF.setText(rs.getString("p_state"));
                pPinF.setText(rs.getString("p_pin"));

                prevClassF.setText(rs.getString("previous_class"));
                presClassF.setText(rs.getString("present_class"));
                mediumF.setText(rs.getString("medium"));
                categoryF.setText(rs.getString("category"));
                rteF.setText(rs.getString("rte"));

                bankNameF.setText(rs.getString("bank_name"));
                branchF.setText(rs.getString("branch_name"));
                accNoF.setText(rs.getString("account_no"));
                ifscF.setText(rs.getString("ifsc"));
                bplF.setText(rs.getString("bpl"));

                photoPathF.setText(rs.getString("photo_path"));
                aadharPathF.setText(rs.getString("aadhar_path"));
                tcPathF.setText(rs.getString("tc_path"));
                birthCertPathF.setText(rs.getString("birth_cert_path"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private void saveChanges() {
        String sql = "UPDATE students SET " +
                "name=?, dob=?, gender=?, aadhar=?, contact=?, whatsapp=?, " +
                "father_name=?, father_aadhar=?, mother_name=?, mother_aadhar=?, " +
                "village=?, post=?, ps=?, district=?, state=?, pin=?, " +
                "p_village=?, p_post=?, p_ps=?, p_district=?, p_state=?, p_pin=?, " +
                "previous_class=?, present_class=?, medium=?, category=?, rte=?, " +
                "bank_name=?, branch_name=?, account_no=?, ifsc=?, bpl=?, " +
                "photo_path=?, aadhar_path=?, tc_path=?, birth_cert_path=? " +
                "WHERE id = ?";

        try (Connection con = DBConnection.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            int i = 1;
            ps.setString(i++, nameF.getText());
            ps.setString(i++, DateUtils.formatDate(dobChooser.getDate()));
            ps.setString(i++, genderCB.getSelectedItem().toString());
            ps.setString(i++, aadharF.getText());
            ps.setString(i++, contactF.getText());
            ps.setString(i++, whatsappF.getText());

            ps.setString(i++, fatherNameF.getText());
            ps.setString(i++, fatherAadharF.getText());
            ps.setString(i++, motherNameF.getText());
            ps.setString(i++, motherAadharF.getText());

            ps.setString(i++, villageF.getText());
            ps.setString(i++, postF.getText());
            ps.setString(i++, psF.getText());
            ps.setString(i++, districtF.getText());
            ps.setString(i++, stateF.getText());
            ps.setString(i++, pinF.getText());

            ps.setString(i++, pVillageF.getText());
            ps.setString(i++, pPostF.getText());
            ps.setString(i++, pPsF.getText());
            ps.setString(i++, pDistrictF.getText());
            ps.setString(i++, pStateF.getText());
            ps.setString(i++, pPinF.getText());

            ps.setString(i++, prevClassF.getText());
            ps.setString(i++, presClassF.getText());
            ps.setString(i++, mediumF.getText());
            ps.setString(i++, categoryF.getText());
            ps.setString(i++, rteF.getText());

            ps.setString(i++, bankNameF.getText());
            ps.setString(i++, branchF.getText());
            ps.setString(i++, accNoF.getText());
            ps.setString(i++, ifscF.getText());
            ps.setString(i++, bplF.getText());

            ps.setString(i++, photoPathF.getText());
            ps.setString(i++, aadharPathF.getText());
            ps.setString(i++, tcPathF.getText());
            ps.setString(i++, birthCertPathF.getText());

            ps.setString(i++, dbId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Student updated successfully!");
                saved = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update student.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
        }
    }

    public boolean isSaved() {
        return saved;
    }
}
