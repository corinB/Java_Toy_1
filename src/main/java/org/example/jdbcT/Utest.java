package org.example.jdbcT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Utest {
    public static void main(String[] args)throws  Exception {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3307/hr?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "root1234";

        conn = DriverManager.getConnection(url, user, password);
        System.out.println("Connected to the database");
        String sql = "Update usrt_t set name = ? where phone_nume = ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, "백백백");
        ps.setString(2, "010-4686-1679");
        ps.executeUpdate();
    }
}
