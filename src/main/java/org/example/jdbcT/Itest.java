package org.example.jdbcT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Itest {
    public static void main(String[] args) throws Exception {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3307/hr?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "root1234";

        conn = DriverManager.getConnection(url, user, password);
        System.out.println("Connected to the database");
        String sql = "Insert into usrt_t (name, phone_nume) values (?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "박소빈");
        ps.setString(2, "010-9006-9854");
        ps.executeUpdate();
        System.out.println("Data inserted successfully");
    }
}
