package com.sms.db;

import java.sql.Connection;
import java.sql.Statement;

public class DBInit {

    public static void init() {

        Connection con = null;
        Statement st = null;

        try {
            con = DBConnection.connect();
            st = con.createStatement();

            // 👤 Users Table
            st.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT," +
                    "password TEXT)");

            st.executeUpdate(
                    "INSERT INTO users (username, password) " +
                            "SELECT 'admin', '1234' " +
                            "WHERE NOT EXISTS (SELECT 1 FROM users WHERE username='admin')"
            );

            // 🎓 Students Table
            st.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "student_id TEXT," +

                    "name TEXT, dob TEXT, gender TEXT, aadhar TEXT, contact TEXT, whatsapp TEXT," +

                    "father_name TEXT, father_aadhar TEXT, mother_name TEXT, mother_aadhar TEXT," +

                    "village TEXT, post TEXT, ps TEXT, district TEXT, state TEXT, pin TEXT," +

                    "p_village TEXT, p_post TEXT, p_ps TEXT, p_district TEXT, p_state TEXT, p_pin TEXT," +

                    "previous_class TEXT, present_class TEXT, tc_submitted TEXT, medium TEXT, proof_of_age TEXT, category TEXT, rte TEXT," +

                    "bank_name TEXT, branch_name TEXT, account_no TEXT, ifsc TEXT, bpl TEXT, disadvantage TEXT, homeless TEXT," +

                    "photo_path TEXT, birth_cert_path TEXT, aadhar_path TEXT, tc_path TEXT" +
                    ")");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 🔥 VERY IMPORTANT (LOCK FIX)
            try {
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}