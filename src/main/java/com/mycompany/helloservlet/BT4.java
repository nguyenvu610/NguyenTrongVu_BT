package com.mycompany.helloservlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "BT4", urlPatterns = {"/login"})
public class BT4 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT4 - Đăng nhập</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>BT4: Form đăng nhập</h1>");
            out.println("<form method='post' action='login'>");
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

        boolean success = "admin".equals(username) && "123".equals(password);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT4 - Kết quả đăng nhập</title>");
            out.println("</head>");
            out.println("<body>");
            if (success) {
                out.println("<h1>Đăng nhập thành công</h1>");
            } else {
                out.println("<h1>Sai tài khoản hoặc mật khẩu</h1>");
            }
            out.println("</body>");
            out.println("</html>");
        }
    }
}


