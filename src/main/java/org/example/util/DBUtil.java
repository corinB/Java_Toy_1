package org.example.util;

import org.example.dto.UserDto;

import java.sql.*;

public class DBUtil {
    private static final String url = "jdbc:mysql://localhost:3307/hr?useSSL=false&serverTimezone=UTC";
    private static final String user = "root";
    private static final String password = "root1234";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        return DriverManager.getConnection(url, user, password);
    }

    public static Connection getConnection(String url, String user, String password) throws SQLException, ClassNotFoundException {
        return DriverManager.getConnection(url, user, password);
    }

    public static void close(Connection connection){
        if(connection != null){
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void close(Connection connection, PreparedStatement preparedStatement){
        if(preparedStatement != null){
            try {
                preparedStatement.close();
                close(connection);
            }catch (SQLException e){
                throw new RuntimeException(e);
            }
        }
    }

    public static void close(Connection connection, PreparedStatement preparedStatement, ResultSet resultSet){
        if (resultSet != null) {
            try {
                resultSet.close();
                close(connection, preparedStatement);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public static int checkResult(int count, PreparedStatement ps) throws SQLException {
        if (count > 0) {
            var rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return -1;
    }

    public static int checkResult(int count, int id) throws SQLException {
        if (count > 0) {
            return id;
        }
        return -1;
    }


}
