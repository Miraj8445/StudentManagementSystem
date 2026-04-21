package com.sms.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    public static Connection connect() {

        Connection con = null;

        try {
            con = DriverManager.getConnection("jdbc:sqlite:sms.db");

            // 🔥 TABLE CREATE (AUTO)
            Statement st = con.createStatement();

            // 🔹 Students Table
            st.execute("CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "student_id TEXT," +
                    "name TEXT" +
                    ")");

            // 🔹 Results Table
            st.execute("CREATE TABLE IF NOT EXISTS results (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "student_id TEXT," +
                    "name TEXT," +
                    "class TEXT," +
                    "school TEXT," +
                    "subject1 INTEGER," +
                    "subject2 INTEGER," +
                    "subject3 INTEGER," +
                    "subject4 INTEGER," +
                    "subject5 INTEGER," +
                    "total INTEGER," +
                    "percentage REAL" +
                    ")");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}