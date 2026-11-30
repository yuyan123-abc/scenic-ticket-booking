package com.example.scenic.web;
import com.example.scenic.service.ReservationService;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;
import java.time.LocalDate;
@WebServlet("/reservations/add")
public class ReservationAddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            int ticketId = Integer.parseInt(req.getParameter("ticketId"));
            String visitor = req.getParameter("visitorName");
            LocalDate date = LocalDate.parse(req.getParameter("visitDate"));
            new ReservationService().create(ticketId, visitor, date);
            resp.sendRedirect(req.getContextPath() + "/reservations");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/tickets.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "预约失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }
}
