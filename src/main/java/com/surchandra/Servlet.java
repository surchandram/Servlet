package com.surchandra;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

public class Servlet extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res){

        System.out.println("hello");

        res.setContentType("text/html");

        res.getWriter().println("hello mr billionaire");
        PrintWriter out = res.getWriter();
        out.println("<h2><b>hello</b></h2>");
    }
}
