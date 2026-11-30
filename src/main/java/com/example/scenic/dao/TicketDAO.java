package com.example.scenic.dao;
import com.example.scenic.entity.Ticket;
import com.example.scenic.util.DBUtil;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
public class TicketDAO {
    public List<Ticket> listAvailable() throws SQLException {
        String sql = "SELECT id,name,price,stock,valid_until FROM ticket WHERE stock>0 ORDER BY id";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Ticket> list = new ArrayList<>();
            while (rs.next()) {
                Ticket t = new Ticket();
                t.setId(rs.getInt("id"));
                t.setName(rs.getString("name"));
                t.setPrice(rs.getBigDecimal("price"));
                t.setStock(rs.getInt("stock"));
                t.setValidUntil(rs.getDate("valid_until").toLocalDate());
                list.add(t);
            }
            return list;
        }
    }
    public int getStock(int ticketId) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT stock FROM ticket WHERE id=?")) {
            ps.setInt(1, ticketId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getInt(1) : 0; }
        }
    }
    public void decreaseStock(int ticketId) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE ticket SET stock=stock-1 WHERE id=? AND stock>0")) {
            ps.setInt(1, ticketId);
            ps.executeUpdate();
        }
    }
}
