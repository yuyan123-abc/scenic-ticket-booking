package com.example.scenic.service;
import com.example.scenic.dao.CheckinDAO;
import com.example.scenic.dao.ReservationDAO;
import java.sql.SQLException;
public class CheckinService {
    private final ReservationDAO reservationDAO = new ReservationDAO();
    private final CheckinDAO checkinDAO = new CheckinDAO();
    public void checkin(int reservationId, String operator) throws SQLException {
        String status = reservationDAO.getStatus(reservationId);
        if (status == null) throw new IllegalArgumentException("预约凭证不存在");
        if ("已核销".equals(status)) throw new IllegalArgumentException("该凭证已核销");
        reservationDAO.markChecked(reservationId);
        checkinDAO.insert(reservationId, operator);
    }
}
