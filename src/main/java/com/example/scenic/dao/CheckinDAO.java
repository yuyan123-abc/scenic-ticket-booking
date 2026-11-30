package com.example.scenic.dao;
import com.example.scenic.util.DBUtil;
import java.sql.*;
public class CheckinDAO {
    public void insert(int reservationId, String operator) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO checkin(reservation_id,operator) VALUES(?,?)")) {
            ps.setInt(1, reservationId);
            ps.setString(2, operator);
            ps.executeUpdate();
        }
    }
}
