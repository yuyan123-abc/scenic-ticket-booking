package com.example.scenic.web;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String u = req.getParameter("username");
        String p = req.getParameter("password");
        if ("staff".equals(u) && "123456".equals(p)) {
            HttpSession s = req.getSession();
            s.setAttribute("loginUser", u);
            s.setMaxInactiveInterval(1800);
            resp.sendRedirect(req.getContextPath() + "/tickets");
        } else {
            req.setAttribute("error", "用户名或密码错误");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}
