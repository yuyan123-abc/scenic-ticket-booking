package com.example.scenic.web;
import com.example.scenic.service.CheckinService;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;
@WebServlet("/checkin")
public class CheckinServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(req.getParameter("reservationId"));
            String operator = (String) req.getSession().getAttribute("loginUser");
            new CheckinService().checkin(id, operator);
            resp.sendRedirect(req.getContextPath() + "/reservations");
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/reservations").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "核销失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }
}
