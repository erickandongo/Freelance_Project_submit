package org.example.freelance.Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL =
            "jdbc:mysql://localhost:3306/Freelance";
    private static final String USER = "root";
    private static final String PASSWORD = "Senseya@&12345";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}





