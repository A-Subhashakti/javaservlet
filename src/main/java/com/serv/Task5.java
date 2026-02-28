package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class Task5 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int a = Integer.parseInt(req.getParameter("a"));
        int b = Integer.parseInt(req.getParameter("b"));

        res.getWriter().println("Greater = " + (a > b ? a : b));
    }
}