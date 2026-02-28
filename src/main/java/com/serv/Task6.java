package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class Task6 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        double p = Double.parseDouble(req.getParameter("p"));
        double r = Double.parseDouble(req.getParameter("r"));
        double t = Double.parseDouble(req.getParameter("t"));

        double si = (p * r * t) / 100;

        res.getWriter().println("Simple Interest = " + si);
    }
}