package com.mycompany.helloservlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "BT3", urlPatterns = {"/sum"})
public class BT3 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT3 - Tính tổng hai số</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>BT3: Tính tổng hai số (POST)</h1>");
            out.println("<form method='post' action='sum'>");
            out.println("<label>a: <input type='number' name='a' required></label><br>");
            out.println("<label>b: <input type='number' name='b' required></label><br>");
            out.println("<button type='submit'>Tính tổng</button>");
            out.println("</form>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String aParam = request.getParameter("a");
        String bParam = request.getParameter("b");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT3 - Kết quả</title>");
            out.println("</head>");
            out.println("<body>");
            try {
                long a = Long.parseLong(aParam);
                long b = Long.parseLong(bParam);
                long sum = a + b;
                out.println("<h1>Tổng của " + a + " và " + b + " là: " + sum + "</h1>");
            } catch (NumberFormatException e) {
                out.println("<h1>Giá trị nhập không hợp lệ. Vui lòng nhập số.</h1>");
            }
            out.println("</body>");
            out.println("</html>");
        }
    }
}


