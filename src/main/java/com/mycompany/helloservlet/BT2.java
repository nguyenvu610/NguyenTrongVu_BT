package com.mycompany.helloservlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "BT2", urlPatterns = {"/greet"})
public class BT2 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String displayName = (name == null || name.trim().isEmpty()) ? "" : (" " + name.trim());

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT2 - Greeting</title>");
            out.println("</head>");
            out.println("<body>");
            if (displayName.isEmpty()) {
                out.println("<h1>Xin chào, chào mừng bạn đến với lập trình Servlet!</h1>");
            } else {
                out.println("<h1>Xin chào" + displayName + ", chào mừng bạn đến với lập trình Servlet!</h1>");
            }
            out.println("</body>");
            out.println("</html>");
        }
    }
}


