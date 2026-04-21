package com.sms.utils;

import com.sms.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentIdGenerator {

    public static String generateId() {

        String prefix = Session.schoolName.equals("Ideal Public School") ? "IPS" : "DM";

        int count = 0;

        try {
            Connection con = DBConnection.connect();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM students WHERE student_id LIKE ?"
            );

            ps.setString(1, prefix + "%");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        int next = count + 1;

        return prefix + "-" + String.format("%04d", next);
    }
}