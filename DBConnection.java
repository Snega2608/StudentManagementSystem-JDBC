package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Database URL
    private static final String URL = "jdbc:mysql://localhost:3306/college";

    // MySQL username
    private static final String USERNAME = "root";

    // MySQL password
    private static final String PASSWORD = "Snega@2004";

    // Method to create and return a database connection
    public static Connection getConnection() {

        Connection con = null;

        try {
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }
}