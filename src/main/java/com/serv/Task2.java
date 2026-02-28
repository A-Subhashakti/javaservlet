package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class Task2 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int a = Integer.parseInt(req.getParameter("n1"));
        int b = Integer.parseInt(req.getParameter("n2"));

        res.getWriter().println("Sum = " + (a + b));
    }
}