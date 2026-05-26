package com.mycompany.siak2026.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class KoneksiDatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/siak2026";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Berhasil konek ke database!");
            return conn;
        } catch (SQLException e) {
            System.out.println("Gagal konek: " + e.getMessage());
            return null;
        }
    }
}
