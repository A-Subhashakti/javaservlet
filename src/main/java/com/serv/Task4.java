package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;


public class Task4 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.getWriter().println("<h3>Student Details</h3>");
        res.getWriter().println("Name: " + req.getParameter("name"));
        res.getWriter().println("<br>Roll: " + req.getParameter("roll"));
        res.getWriter().println("<br>Course: " + req.getParameter("course"));
    }
}