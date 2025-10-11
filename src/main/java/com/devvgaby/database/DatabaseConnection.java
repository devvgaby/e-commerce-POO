package com.devvgaby.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://wagnerweinert.com.br:3306/tads24_gabrielly";
    private static final String USER = "tads24_gabrielly";
    private static final String PASSWORD = "tads24_gabrielly";

    private static Connection conn = null; 

    private DatabaseConnection() {}

    public static Connection getConnection() {
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Connection created successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return conn;
    }
}
