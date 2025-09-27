package com.mycompany.helloservlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "BT6Login", urlPatterns = {"/login6"})
public class BT6Login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT6 - Đăng nhập</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>BT6: Form đăng nhập</h1>");
            out.println("<form method='post' action='login6'>");
            out.println("<label>Username: <input type='text' name='username' required></label><br>");
            out.println("<label>Password: <input type='password' name='password' required></label><br>");
            out.println("<button type='submit'>Đăng nhập</button>");
            out.println("</form>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("admin".equals(username) && "123".equals(password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);
            response.sendRedirect(request.getContextPath() + "/home6");
            return;
        }

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT6 - Đăng nhập</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Sai tài khoản hoặc mật khẩu</h1>");
            out.println("<p><a href='" + request.getContextPath() + "/login6'>Thử lại</a></p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}


