package com.sms.db;

import java.sql.Connection;
import java.sql.Statement;

public class DBInit {

    public static void init() {
        try {
            Connection con = DBConnection.connect();
            Statement st = con.createStatement();

            st.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT," +
                    "password TEXT)");

            st.executeUpdate(
                    "INSERT INTO users (username, password) " +
                            "SELECT 'admin', '1234' " +
                            "WHERE NOT EXISTS (SELECT 1 FROM users WHERE username='admin')"
            );
            st.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "class TEXT," +
                    "school TEXT)");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}