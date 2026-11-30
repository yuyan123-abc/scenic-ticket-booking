package com.example.scenic.web.filter;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;
@WebFilter(urlPatterns = {"/reservations", "/reservations/*", "/checkin", "/guides"})
public class AuthFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        if (r.getSession().getAttribute("loginUser") == null) {
            ((HttpServletResponse) resp).sendRedirect(r.getContextPath() + "/login.jsp");
            return;
        }
        chain.doFilter(req, resp);
    }
}
