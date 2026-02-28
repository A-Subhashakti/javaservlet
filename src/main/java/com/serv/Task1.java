package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class Task1 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");

        PrintWriter out = res.getWriter();
        out.println("Name: " + name);
        out.println("<br>Email: " + email);
    }
}