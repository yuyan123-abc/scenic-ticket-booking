package com.example.scenic.dao;
import com.example.scenic.entity.Reservation;
import com.example.scenic.util.DBUtil;
import java.sql.*;
import java.util.*;
public class ReservationDAO {
    public List<Reservation> listAll() throws SQLException {
        String sql = "SELECT r.id,r.ticket_id,t.name,r.visitor_name,r.visit_date,r.status "
                   + "FROM reservation r JOIN ticket t ON t.id=r.ticket_id ORDER BY r.id DESC";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Reservation> list = new ArrayList<>();
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setTicketId(rs.getInt("ticket_id"));
                r.setTicketName(rs.getString("name"));
                r.setVisitorName(rs.getString("visitor_name"));
                r.setVisitDate(rs.getDate("visit_date").toLocalDate());
                r.setStatus(rs.getString("status"));
                list.add(r);
            }
            return list;
        }
    }
    public void insert(int ticketId, String visitor, java.time.LocalDate date) throws SQLException {
        String sql = "INSERT INTO reservation(ticket_id,visitor_name,visit_date,status) VALUES(?,?,?,'已预约')";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, ticketId);
            ps.setString(2, visitor);
            ps.setDate(3, java.sql.Date.valueOf(date));
            ps.executeUpdate();
        }
    }
    public String getStatus(int id) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT status FROM reservation WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getString(1) : null; }
        }
    }
    public void markChecked(int id) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE reservation SET status='已核销' WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
