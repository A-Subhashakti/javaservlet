package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;


public class Task3 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        double c = Double.parseDouble(req.getParameter("c"));
        double f = (c * 9/5) + 32;

        res.getWriter().println("Fahrenheit = " + f);
    }
}