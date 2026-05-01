package com.sms.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect() {

        try {
            // 🔥 Cross-platform DB path (Mac + Windows + EXE)
            String dbPath = System.getProperty("user.dir") + "/sms.db";

            System.out.println("DB PATH: " + dbPath); // 👈 DEBUG

            return DriverManager.getConnection("jdbc:sqlite:" + dbPath);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}