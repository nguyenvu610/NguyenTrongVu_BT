package com.mycompany.helloservlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "BT6Home", urlPatterns = {"/home6"})
public class BT6Home extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);
        String username = session == null ? null : (String) session.getAttribute("username");

        if (username == null || username.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login6");
            return;
        }

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT6 - Home</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Xin chào, " + username + "</h1>");
            out.println("<p><a href='" + request.getContextPath() + "/logout6'>Đăng xuất</a></p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}


