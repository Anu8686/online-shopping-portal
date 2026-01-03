package com.newservlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AmdProductServlet")
public class GetAllProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public GetAllProductServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Manage Product</title>");
        out.println("<link rel='stylesheet' href='css/bootstrap.min.css'>");
        out.println("<style>");
        out.println("body { padding: 20px; font-family: Arial; }");
        out.println(".form-box { max-width: 500px; margin: auto; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='form-box'>");
        out.println("<h2 class='text-center'>Add / Update / Delete Product</h2>");
        out.println("<form method='post' action='AmdProductServlet'>");

        out.println("<div class='form-group'>");
        out.println("<label>Product ID:</label>");
        out.println("<input type='text' name='id' class='form-control' required>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Product Name:</label>");
        out.println("<input type='text' name='name' class='form-control'>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Price:</label>");
        out.println("<input type='text' name='price' class='form-control'>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Action:</label>");
        out.println("<select name='action' class='form-control'>");
        out.println("<option value='add'>Add</option>");
        out.println("<option value='update'>Update</option>");
        out.println("<option value='delete'>Delete</option>");
        out.println("</select>");
        out.println("</div>");

        out.println("<button type='submit' class='btn btn-primary btn-block'>Submit</button>");
        out.println("</form>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String price = request.getParameter("price");
        String action = request.getParameter("action");

        // Placeholder: You can replace this with DAO logic to interact with the database.
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");

        out.println("<h3 style='text-align:center;'>");
        switch (action) {
            case "add":
                out.println("Product Added: ID=" + id + ", Name=" + name + ", Price=" + price);
                break;
            case "update":
                out.println("Product Updated: ID=" + id + ", Name=" + name + ", Price=" + price);
                break;
            case "delete":
                out.println("Product Deleted: ID=" + id);
                break;
            default:
                out.println("Invalid Action");
        }
        out.println("</h3>");
    }
}