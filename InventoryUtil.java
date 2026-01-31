package com.inventory.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class InventoryUtil {public static Connection getConnection() {
    Connection con = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/inventorydb?useSSL=false&serverTimezone=UTC",
            "root", "root"
        );
        System.out.println("DB CONNECTED SUCCESSFULLY");
    } catch (Exception e) {
        e.printStackTrace();   // <-- VERY IMPORTANT
    }
    return con;
}
}
