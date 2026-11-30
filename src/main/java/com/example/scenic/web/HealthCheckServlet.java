package com.example.scenic.web;
import com.example.scenic.util.DBUtil;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;
@WebServlet("/health")
public class HealthCheckServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        String db = DBUtil.isConnected() ? "connected" : "disconnected";
        resp.getWriter().print("{\"status\":\"UP\",\"db\":\"" + db + "\"}");
    }
}
