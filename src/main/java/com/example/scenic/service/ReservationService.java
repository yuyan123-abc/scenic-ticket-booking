package com.example.scenic.service;
import com.example.scenic.dao.*;
import java.sql.SQLException;
import java.time.LocalDate;
public class ReservationService {
    private final TicketDAO ticketDAO = new TicketDAO();
    private final ReservationDAO reservationDAO = new ReservationDAO();
    public void create(int ticketId, String visitor, LocalDate visitDate) throws SQLException {
        if (visitor == null || visitor.trim().isEmpty())
            throw new IllegalArgumentException("游客姓名不能为空");
        if (visitDate == null || visitDate.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("预约日期不能早于今天");
        if (ticketDAO.getStock(ticketId) <= 0)
            throw new IllegalArgumentException("门票库存不足");
        reservationDAO.insert(ticketId, visitor, visitDate);
        ticketDAO.decreaseStock(ticketId);
    }
}
