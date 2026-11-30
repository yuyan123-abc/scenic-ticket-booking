package com.example.scenic.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public final class DBUtil {
    private static final String URL = env("SCENIC_DB_URL",
        "jdbc:mysql://localhost:3306/scenic?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true");
    private static final String USER = env("SCENIC_DB_USER", "scenic_app");
    private static final String PASSWORD = env("SCENIC_DB_PASSWORD", "change_me");
    private DBUtil() {}
    private static String env(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isEmpty()) ? def : v;
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static boolean isConnected() {
        try (Connection c = getConnection()) { return c.isValid(2); }
        catch (SQLException e) { return false; }
    }
}
