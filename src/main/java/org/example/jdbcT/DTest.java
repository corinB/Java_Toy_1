package org.example.jdbcT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DTest {
    public static void main(String[] args) throws Exception{
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3307/hr?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "root1234";
        conn = DriverManager.getConnection(url, user, password);
        System.out.println("Connected to the database");
        String sql = "Delete from usrt_t where phone_nume = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "010-4686-1679");
        ps.executeUpdate();
    }
}
