package com.mycompany.helloservlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "BT5", urlPatterns = {"/users"})
public class BT5 extends HttpServlet {

    private static class User {
        private final int id;
        private final String name;
        private final String email;

        private User(int id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        User[] users = new User[] {
            new User(1, "An", "an@gmail.com"),
            new User(2, "Binh", "binh@gmail.com")
        };

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>BT5 - Danh sách người dùng</title>");
            out.println("<style>table,th,td{border:1px solid #000;border-collapse:collapse;padding:6px;} th{background:#f2f2f2;}</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>BT5: Truyền dữ liệu qua RequestDispatcher - Danh sách người dùng</h1>");
            out.println("<table>");
            out.println("<thead><tr><th>ID</th><th>Tên</th><th>Email</th></tr></thead>");
            out.println("<tbody>");
            for (User u : users) {
                out.println("<tr><td>" + u.id + "</td><td>" + u.name + "</td><td>" + u.email + "</td></tr>");
            }
            out.println("</tbody>");
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}


