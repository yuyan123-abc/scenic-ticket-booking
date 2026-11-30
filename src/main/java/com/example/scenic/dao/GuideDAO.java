package com.example.scenic.dao;
import com.example.scenic.entity.Guide;
import com.example.scenic.util.DBUtil;
import java.sql.*;
import java.util.*;
public class GuideDAO {
    public List<Guide> listAll() throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id,name,spots,minutes FROM guide ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            List<Guide> list = new ArrayList<>();
            while (rs.next()) {
                Guide g = new Guide();
                g.setId(rs.getInt("id"));
                g.setName(rs.getString("name"));
                g.setSpots(rs.getString("spots"));
                g.setMinutes(rs.getInt("minutes"));
                list.add(g);
            }
            return list;
        }
    }
}
