package com.sms.utils;

import com.sms.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentIdGenerator {

    public static String generateId() {

        String prefix = Session.schoolName.equals("Ideal Public School") ? "IPS" : "DM";

        try (Connection con = DBConnection.connect()) {
            
            // Start checking from 1 onwards to find the first available gap
            for (int i = 1; i <= 9999; i++) {
                String candidateId = prefix + "-" + String.format("%04d", i);
                
                String sql = "SELECT 1 FROM students WHERE student_id = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, candidateId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            // This ID is not in the database, so it's available
                            return candidateId;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fallback or if all 9999 are taken (unlikely)
        return prefix + "-9999";
    }
}