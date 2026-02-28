package com.serv;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class Task9 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String[] skills = req.getParameterValues("skills");

        for(String s : skills){
            res.getWriter().println(s + "<br>");
        }
    }
}