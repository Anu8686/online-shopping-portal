package com.newservlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SearchServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Search Product</title></head><body>");
        out.println("<h2>Search Product</h2>");
        out.println("<form method='post' action='SearchServlet'>");
        out.println("Enter Product Name or ID: <input type='text' name='query'>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String query = request.getParameter("query");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Simulated match (replace with DAO logic)
        if ("101".equals(query) || "Sofa".equalsIgnoreCase(query)) {
            out.println("<h3>Product Found:</h3>");
            out.println("ID: 101<br>Name: Sofa<br>Price: 25000");
        } else {
            out.println("<h3>No product found for: " + query + "</h3>");
        }
    }
}