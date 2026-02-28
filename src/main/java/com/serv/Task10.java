package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class Task10 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.getWriter().println("HTTP Method Used: " + req.getMethod());
    }
}