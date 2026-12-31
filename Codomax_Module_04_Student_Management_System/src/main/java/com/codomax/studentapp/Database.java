package com.codomax.studentapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Database {
    private Database() {}

    public static Connection getConnection() throws SQLException {
        String url = env("MYSQL_URL",
                "jdbc:mysql://localhost:3306/codomax_student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
        String user = env("MYSQL_USER", "root");
        String password = env("MYSQL_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }

    private static String env(String key, String fallback) {
        String value = System.getenv(key);
        return value == null ? fallback : value;
    }
}
