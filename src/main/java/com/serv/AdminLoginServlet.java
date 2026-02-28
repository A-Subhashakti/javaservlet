package com.serv;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if(user.equals("admin") && pass.equals("1234")) {

            out.println("<h2>Admin Login Successful</h2>");

        } else {

            out.println("<h2>Invalid Credentials</h2>");
            out.println("<a href='admin.html'>Try Again</a>");
        }
    }
}